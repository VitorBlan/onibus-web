package com.desafio.onibus.entities;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

// Teste de UNIDADE: testa só a classe, sem Spring e sem banco. Roda em milissegundos.
class CartaoTransporteTest {

    @Test
    @DisplayName("Cartão novo começa com saldo zero")
    void cartaoNovoComecaZerado() {
        CartaoTransporte cartao = new CartaoTransporte(1001, "Maria");

        assertEquals(0.0, cartao.getSaldo());
    }

    @Test
    @DisplayName("Recarga soma o valor ao saldo")
    void recargaSomaAoSaldo() {
        CartaoTransporte cartao = new CartaoTransporte(1001, "Maria");

        cartao.recarregar(10.0);
        cartao.recarregar(5.0);

        assertEquals(15.0, cartao.getSaldo(), 0.001);
    }

    @Test
    @DisplayName("Recarga com valor zero ou negativo é recusada")
    void recargaInvalida() {
        CartaoTransporte cartao = new CartaoTransporte(1001, "Maria");

        assertThrows(IllegalArgumentException.class, () -> cartao.recarregar(0));
        assertThrows(IllegalArgumentException.class, () -> cartao.recarregar(-5));
        assertEquals(0.0, cartao.getSaldo());
    }

    @Test
    @DisplayName("Pagar passagem desconta a tarifa")
    void pagarPassagemDescontaTarifa() {
        CartaoTransporte cartao = new CartaoTransporte(1001, "Maria");
        cartao.recarregar(10.0);

        cartao.pagarPassagem();

        assertEquals(10.0 - CartaoTransporte.TARIFA, cartao.getSaldo(), 0.001);
    }

    @Test
    @DisplayName("Não deixa passar na catraca sem saldo suficiente")
    void saldoInsuficiente() {
        CartaoTransporte cartao = new CartaoTransporte(1001, "Maria");
        cartao.recarregar(3.0);

        assertThrows(IllegalStateException.class, cartao::pagarPassagem);
        assertEquals(3.0, cartao.getSaldo(), 0.001); // saldo não muda
    }

    @Test
    @DisplayName("Saldo exatamente igual à tarifa permite passar e zera o cartão")
    void saldoExato() {
        CartaoTransporte cartao = new CartaoTransporte(1001, "Maria");
        cartao.recarregar(CartaoTransporte.TARIFA);

        cartao.pagarPassagem();

        assertEquals(0.0, cartao.getSaldo(), 0.001);
    }
}
