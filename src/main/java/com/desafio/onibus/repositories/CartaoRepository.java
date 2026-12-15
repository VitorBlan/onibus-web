package com.desafio.onibus.repositories;

import com.desafio.onibus.entities.CartaoTransporte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartaoRepository extends JpaRepository<CartaoTransporte, Long> {

    // O Spring cria a consulta sozinho só pelo nome do método
    boolean existsByNumero(Integer numero);
}
