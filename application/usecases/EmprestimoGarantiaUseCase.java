package com.joaopedro.desafio_backend_br_emprestimos.application.usecases;

import com.joaopedro.desafio_backend_br_emprestimos.domain.entities.Cliente;
import com.joaopedro.desafio_backend_br_emprestimos.domain.entities.Emprestimos;
import com.joaopedro.desafio_backend_br_emprestimos.domain.enums.TipoEmprestimo;
import com.joaopedro.desafio_backend_br_emprestimos.domain.repositories.ClienteRepository;
import com.joaopedro.desafio_backend_br_emprestimos.interfaces.dto.ClienteResponseDTO;

import java.math.BigDecimal;

public class EmprestimoGarantiaUseCase {
    private final ClienteRepository clienteRepository;

    public EmprestimoGarantiaUseCase (ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public Cliente porSalarioInferior (Cliente cliente, ClienteResponseDTO response) {
        Emprestimos emprestimos = new Emprestimos(TipoEmprestimo.GARANTIA, 3);

        if (cliente.getRenda() != null && cliente.getRenda().compareTo(new BigDecimal(3000)) < 0) {
            response.getEmprestimos().add(emprestimos);
        }

        clienteRepository.save(cliente);
        return cliente;
    }

    public Cliente porSalarioIdadeLocalidade (Cliente cliente, ClienteResponseDTO response) {
        Emprestimos emprestimos = new Emprestimos(TipoEmprestimo.GARANTIA, 3);

        BigDecimal min = new BigDecimal(3000);
        BigDecimal max = new BigDecimal(5000);

        if (cliente.getRenda() != null && cliente.getRenda().compareTo(min) >= 0 && cliente.getRenda().compareTo(max) <= 0
                && cliente.getIdade() < 30
                && "SP".equals(cliente.getLocalizacao())) {
            response.getEmprestimos().add(emprestimos);
        }

        clienteRepository.save(cliente);
        return cliente;
    }
}
