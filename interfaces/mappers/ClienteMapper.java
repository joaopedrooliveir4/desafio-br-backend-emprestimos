package com.joaopedro.desafio_backend_br_emprestimos.interfaces.mappers;

import com.joaopedro.desafio_backend_br_emprestimos.domain.entities.Cliente;
import com.joaopedro.desafio_backend_br_emprestimos.domain.entities.Emprestimos;
import com.joaopedro.desafio_backend_br_emprestimos.interfaces.dto.ClienteRequestDTO;
import com.joaopedro.desafio_backend_br_emprestimos.interfaces.dto.ClienteResponseDTO;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ClienteMapper {
    public ClienteResponseDTO toResponse(ClienteRequestDTO request) {
        List<Emprestimos> emprestimos = new ArrayList<>();
        if (request == null) throw new IllegalArgumentException("Request não pode ser nulo");
        return new ClienteResponseDTO(request.getNome(), emprestimos);
    }

    public Cliente toEntity(ClienteRequestDTO request) {
        Cliente cliente = new Cliente();
        cliente.setNome(request.getNome());
        return cliente;
    }
}
