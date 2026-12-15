package com.desafio.onibus.controllers;

import com.desafio.onibus.entities.CartaoTransporte;
import com.desafio.onibus.repositories.CartaoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.flash;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Teste de INTEGRAÇÃO: sobe o Spring inteiro (com banco em memória) e simula cliques na tela.
@SpringBootTest
@AutoConfigureMockMvc
class CartaoControllerTest {

    @Autowired
    private MockMvc mvc; // simula o navegador

    @Autowired
    private CartaoRepository repository;

    @BeforeEach
    void limparBanco() {
        repository.deleteAll();
    }

    @Test
    @DisplayName("A tela principal abre")
    void telaAbre() throws Exception {
        mvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Novo cartão")));
    }

    @Test
    @DisplayName("Cadastrar cartão salva no banco e mostra mensagem de sucesso")
    void cadastrarCartao() throws Exception {
        mvc.perform(post("/cartoes")
                        .param("numero", "1001")
                        .param("passageiro", "Maria Silva")
                        .param("recargaInicial", "10"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"))
                .andExpect(flash().attribute("sucesso", "Cartão 1001 criado para Maria Silva."));

        assertEquals(1, repository.count());
        assertEquals(10.0, repository.findAll().get(0).getSaldo(), 0.001);
    }

    @Test
    @DisplayName("Formulário sem nome mostra erro e não salva")
    void cadastroSemNome() throws Exception {
        mvc.perform(post("/cartoes")
                        .param("numero", "1001")
                        .param("passageiro", ""))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Informe o nome do passageiro.")));

        assertEquals(0, repository.count());
    }

    @Test
    @DisplayName("Não deixa cadastrar dois cartões com o mesmo número")
    void numeroDuplicado() throws Exception {
        repository.save(new CartaoTransporte(1001, "Maria"));

        mvc.perform(post("/cartoes")
                        .param("numero", "1001")
                        .param("passageiro", "João"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Já existe um cartão com o número 1001.")));

        assertEquals(1, repository.count());
    }

    @Test
    @DisplayName("Passar na catraca sem saldo mostra erro")
    void catracaSemSaldo() throws Exception {
        CartaoTransporte cartao = repository.save(new CartaoTransporte(1001, "Maria"));

        mvc.perform(post("/cartoes/{id}/passagem", cartao.getId()))
                .andExpect(redirectedUrl("/"))
                .andExpect(flash().attribute("erro", "Saldo insuficiente para pagar a passagem."));
    }

    @Test
    @DisplayName("Recarga e passagem atualizam o saldo no banco")
    void recargaEPassagem() throws Exception {
        CartaoTransporte cartao = repository.save(new CartaoTransporte(1001, "Maria"));

        mvc.perform(post("/cartoes/{id}/recarga", cartao.getId()).param("valor", "20"))
                .andExpect(redirectedUrl("/"));
        mvc.perform(post("/cartoes/{id}/passagem", cartao.getId()))
                .andExpect(redirectedUrl("/"));

        double saldo = repository.findById(cartao.getId()).orElseThrow().getSaldo();
        assertEquals(20.0 - CartaoTransporte.TARIFA, saldo, 0.001);
    }
}
