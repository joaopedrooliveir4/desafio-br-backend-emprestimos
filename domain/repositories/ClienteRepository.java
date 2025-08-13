package com.joaopedro.desafio_backend_br_emprestimos.domain.repositories;

import com.joaopedro.desafio_backend_br_emprestimos.domain.entities.Cliente;

public interface ClienteRepository {
    Cliente save (Cliente cliente);
}
