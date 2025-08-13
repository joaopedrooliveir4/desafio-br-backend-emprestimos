package com.joaopedro.desafio_backend_br_emprestimos.interfaces.dto;

import com.joaopedro.desafio_backend_br_emprestimos.domain.entities.Emprestimos;

import java.util.ArrayList;
import java.util.List;

public class ClienteResponseDTO {
    private final String cliente;
    private final List<Emprestimos> emprestimos;

    public ClienteResponseDTO(String cliente, List<Emprestimos> emprestimos) {
        this.cliente = cliente;
        this.emprestimos = emprestimos;
    }

    public String getCliente() {
        return cliente;
    }

    public List<Emprestimos> getEmprestimos() {
        return emprestimos;
    }
}
