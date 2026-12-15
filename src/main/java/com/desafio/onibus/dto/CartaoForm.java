package com.desafio.onibus.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

// Representa os dados que chegam do formulário de cadastro
public class CartaoForm {

    @NotNull(message = "Informe o número do cartão.")
    @Positive(message = "O número deve ser positivo.")
    private Integer numero;

    @NotBlank(message = "Informe o nome do passageiro.")
    private String passageiro;

    @PositiveOrZero(message = "A recarga não pode ser negativa.")
    private Double recargaInicial;

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public String getPassageiro() {
        return passageiro;
    }

    public void setPassageiro(String passageiro) {
        this.passageiro = passageiro;
    }

    public Double getRecargaInicial() {
        return recargaInicial;
    }

    public void setRecargaInicial(Double recargaInicial) {
        this.recargaInicial = recargaInicial;
    }
}
