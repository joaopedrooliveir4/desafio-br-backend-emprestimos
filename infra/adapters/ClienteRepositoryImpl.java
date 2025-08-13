package com.joaopedro.desafio_backend_br_emprestimos.infra.adapters;

import com.joaopedro.desafio_backend_br_emprestimos.domain.entities.Cliente;
import com.joaopedro.desafio_backend_br_emprestimos.domain.repositories.ClienteRepository;
import org.springframework.stereotype.Repository;

@Repository
public class ClienteRepositoryImpl implements ClienteRepository {

    @Override
    public Cliente save(Cliente cliente) {
        return cliente;
    }
}
