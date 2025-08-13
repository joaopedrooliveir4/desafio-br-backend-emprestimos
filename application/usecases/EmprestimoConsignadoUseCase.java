package com.joaopedro.desafio_backend_br_emprestimos.application.usecases;

import com.joaopedro.desafio_backend_br_emprestimos.domain.entities.Cliente;
import com.joaopedro.desafio_backend_br_emprestimos.domain.entities.Emprestimos;
import com.joaopedro.desafio_backend_br_emprestimos.domain.enums.TipoEmprestimo;
import com.joaopedro.desafio_backend_br_emprestimos.domain.repositories.ClienteRepository;
import com.joaopedro.desafio_backend_br_emprestimos.interfaces.dto.ClienteResponseDTO;

import java.math.BigDecimal;

public class EmprestimoConsignadoUseCase {
    private final ClienteRepository clienteRepository;

    public EmprestimoConsignadoUseCase(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente porSalarioSuperior (Cliente cliente, ClienteResponseDTO response) {
        Emprestimos emprestimos = new Emprestimos(TipoEmprestimo.CONSIGNADO, 2);

        if (cliente.getRenda() != null && cliente.getRenda().compareTo(new BigDecimal(5000)) >= 0) {
            response.getEmprestimos().add(emprestimos);
        }

        clienteRepository.save(cliente);
        return cliente;
    }
}
