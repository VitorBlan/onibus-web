package com.desafio.onibus.services;

import com.desafio.onibus.dto.CartaoForm;
import com.desafio.onibus.entities.CartaoTransporte;
import com.desafio.onibus.repositories.CartaoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// Camada de regras de negócio: o controller só chama estes métodos
@Service
public class CartaoService {

    private final CartaoRepository repository;

    public CartaoService(CartaoRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<CartaoTransporte> listar() {
        return repository.findAll(Sort.by("numero"));
    }

    @Transactional
    public CartaoTransporte criar(CartaoForm form) {
        if (repository.existsByNumero(form.getNumero())) {
            throw new IllegalArgumentException("Já existe um cartão com o número " + form.getNumero() + ".");
        }
        CartaoTransporte cartao = new CartaoTransporte(form.getNumero(), form.getPassageiro().trim());
        if (form.getRecargaInicial() != null && form.getRecargaInicial() > 0) {
            cartao.recarregar(form.getRecargaInicial());
        }
        return repository.save(cartao);
    }

    @Transactional
    public CartaoTransporte recarregar(Long id, double valor) {
        CartaoTransporte cartao = buscar(id);
        cartao.recarregar(valor);
        return cartao; // o @Transactional salva a alteração automaticamente
    }

    @Transactional
    public CartaoTransporte pagarPassagem(Long id) {
        CartaoTransporte cartao = buscar(id);
        cartao.pagarPassagem();
        return cartao;
    }

    @Transactional
    public void excluir(Long id) {
        repository.delete(buscar(id));
    }

    private CartaoTransporte buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cartão não encontrado."));
    }
}
