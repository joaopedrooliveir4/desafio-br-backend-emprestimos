package com.joaopedro.desafio_backend_br_emprestimos.interfaces.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.br.CPF;

import java.math.BigDecimal;

public class ClienteRequestDTO {
    @NotNull
    private Integer idade;

    // O anotação do validation ajuda a validar o atributo CPF
//    @CPF
    @NotBlank
    private String cpf;
    @NotBlank
    private String nome;
    @NotNull
    private BigDecimal renda;
    @NotBlank
    private String localizacao;

    public ClienteRequestDTO(Integer idade, String cpf, String nome, BigDecimal renda, String localizacao) {
        this.idade = idade;
        this.cpf = cpf;
        this.nome = nome;
        this.renda = renda;
        this.localizacao = localizacao;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BigDecimal getRenda() {
        return renda;
    }

    public void setRenda(BigDecimal renda) {
        this.renda = renda;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }
}
