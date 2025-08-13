package com.joaopedro.desafio_backend_br_emprestimos.domain.entities;

import com.joaopedro.desafio_backend_br_emprestimos.domain.enums.TipoEmprestimo;

public class Emprestimos {
    private TipoEmprestimo tipo;
    private Integer taxa;

    public Emprestimos(TipoEmprestimo tipo, Integer taxa) {
        switch (tipo) {
            case PESSOAL :
                taxa = 4;
                break;
            case GARANTIA:
                taxa = 3;
                break;
            case CONSIGNADO:
                taxa = 2;
                break;
        }

        this.tipo = tipo;
        this.taxa = taxa;
    }

    public TipoEmprestimo getTipo() {
        return tipo;
    }

    public void setTipo(TipoEmprestimo tipo) {
        this.tipo = tipo;
    }

    public Integer getTaxa() {
        return taxa;
    }

    public void setTaxa(Integer taxa) {
        this.taxa = taxa;
    }
}
