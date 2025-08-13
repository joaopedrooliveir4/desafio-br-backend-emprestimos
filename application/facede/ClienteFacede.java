package com.joaopedro.desafio_backend_br_emprestimos.application.facede;

import com.joaopedro.desafio_backend_br_emprestimos.application.usecases.EmprestimoConsignadoUseCase;
import com.joaopedro.desafio_backend_br_emprestimos.application.usecases.EmprestimoGarantiaUseCase;
import com.joaopedro.desafio_backend_br_emprestimos.application.usecases.EmprestimoPessoalUseCase;
import com.joaopedro.desafio_backend_br_emprestimos.domain.entities.Cliente;
import com.joaopedro.desafio_backend_br_emprestimos.interfaces.dto.ClienteResponseDTO;
import org.springframework.stereotype.Service;

@Service
public class ClienteFacede {
    private final EmprestimoConsignadoUseCase consignadoUseCase;
    private final EmprestimoGarantiaUseCase garantiaUseCase;
    private final EmprestimoPessoalUseCase pessoalUseCase;

    public ClienteFacede(EmprestimoConsignadoUseCase consignadoUseCase, EmprestimoGarantiaUseCase garantiaUseCase, EmprestimoPessoalUseCase pessoalUseCase) {
        this.consignadoUseCase = consignadoUseCase;
        this.garantiaUseCase = garantiaUseCase;
        this.pessoalUseCase = pessoalUseCase;
    }

    public void setConsignadoUseCase (Cliente cliente, ClienteResponseDTO response) {
        consignadoUseCase.porSalarioSuperior(cliente, response);
    }

    public void setGarantiaUseCase (Cliente cliente, ClienteResponseDTO response) {
        garantiaUseCase.porSalarioIdadeLocalidade(cliente,response);
        garantiaUseCase.porSalarioInferior(cliente,response);
    }

    public void setPessoalUseCase (Cliente cliente, ClienteResponseDTO response) {
        pessoalUseCase.porSalarioIdadeLocalidade(cliente,response);
        pessoalUseCase.porSalarioInferior(cliente,response);
    }
}
