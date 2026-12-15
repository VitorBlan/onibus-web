package com.desafio.onibus.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class CartaoTransporte {

    public static final double TARIFA = 4.50;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private Integer numero;

    @Column(nullable = false)
    private String passageiro;

    private double saldo;

    // O JPA exige um construtor sem argumentos
    protected CartaoTransporte() {
    }

    public CartaoTransporte(Integer numero, String passageiro) {
        this.numero = numero;
        this.passageiro = passageiro;
    }

    public void recarregar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor da recarga deve ser maior que zero.");
        }
        this.saldo += valor;
    }

    public void pagarPassagem() {
        if (saldo < TARIFA) {
            throw new IllegalStateException("Saldo insuficiente para pagar a passagem.");
        }
        this.saldo -= TARIFA;
    }

    public Long getId() {
        return id;
    }

    public Integer getNumero() {
        return numero;
    }

    public String getPassageiro() {
        return passageiro;
    }

    public void setPassageiro(String passageiro) {
        this.passageiro = passageiro;
    }

    public double getSaldo() {
        return saldo;
    }
}
