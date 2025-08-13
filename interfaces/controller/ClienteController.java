package com.joaopedro.desafio_backend_br_emprestimos.interfaces.controller;

import com.joaopedro.desafio_backend_br_emprestimos.application.facede.ClienteFacede;
import com.joaopedro.desafio_backend_br_emprestimos.domain.entities.Cliente;
import com.joaopedro.desafio_backend_br_emprestimos.domain.entities.Emprestimos;
import com.joaopedro.desafio_backend_br_emprestimos.interfaces.dto.ClienteRequestDTO;
import com.joaopedro.desafio_backend_br_emprestimos.interfaces.dto.ClienteResponseDTO;
import com.joaopedro.desafio_backend_br_emprestimos.interfaces.mappers.ClienteMapper;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("customer-loans")
public class ClienteController {
    private final ClienteMapper mapper;
    private final ClienteFacede facede;

    public ClienteController(ClienteMapper mapper ,ClienteFacede facede) {
        this.mapper = mapper;
        this.facede = facede;
    }

    @PostMapping
    public ClienteResponseDTO salvarCliente(@RequestBody @Valid ClienteRequestDTO request) {
        Cliente cliente = new Cliente(
                request.getIdade(),
                request.getCpf(),
                request.getNome(),
                request.getRenda(),
                request.getLocalizacao()
        );

        ClienteResponseDTO responseDTO = mapper.toResponse(request);

        facede.setConsignadoUseCase(cliente, responseDTO);
        facede.setGarantiaUseCase(cliente, responseDTO);
        facede.setPessoalUseCase(cliente, responseDTO);

        if (responseDTO.getEmprestimos() == null || responseDTO.getEmprestimos().isEmpty()) {
            throw new IllegalStateException("Nenhum empréstimo disponível para este cliente.");
        }

        return responseDTO;
    }
}
