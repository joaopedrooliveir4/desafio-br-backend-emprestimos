package com.joaopedro.desafio_backend_br_emprestimos.infra.config;

import com.joaopedro.desafio_backend_br_emprestimos.application.usecases.EmprestimoConsignadoUseCase;
import com.joaopedro.desafio_backend_br_emprestimos.application.usecases.EmprestimoGarantiaUseCase;
import com.joaopedro.desafio_backend_br_emprestimos.application.usecases.EmprestimoPessoalUseCase;
import com.joaopedro.desafio_backend_br_emprestimos.domain.repositories.ClienteRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ClienteConfig {
    private final ClienteRepository clienteRepository;

    public ClienteConfig(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Bean
    public EmprestimoPessoalUseCase emprestimoPessoalUseCase() {
        return new EmprestimoPessoalUseCase(clienteRepository);
    }

    @Bean
    public EmprestimoConsignadoUseCase emprestimoConsignadoUseCase() {
        return new EmprestimoConsignadoUseCase(clienteRepository);
    }

    @Bean
    public EmprestimoGarantiaUseCase emprestimoGarantiaUseCase() {
        return new EmprestimoGarantiaUseCase(clienteRepository);
    }
}
