package com.simulador.credito_api;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity

public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private int idade;
    private int scoreCredito;
    private Double rendaMensal;
    private boolean possuiRestricao;

    public Cliente(String nome, int idade, int scoreCredito, double rendaMensal, boolean possuiRestricao) {

        this.nome = nome;
        this.idade = idade;
        this.scoreCredito = scoreCredito;
        this.rendaMensal = rendaMensal;
        this.possuiRestricao = possuiRestricao;

    }

    public Cliente(){}



    public Long getId() {
        return id;
    }

    public String getNome() {
        return this.nome;
    }

    public int getIdade() {
        return idade;
    }
    public Double getRendaMensal() {
        return rendaMensal;
    }

    public int getScoreCredito() {
        return scoreCredito;
    }
    
    public boolean isPossuiRestricao() {
        return possuiRestricao;
    }
}
