package com.simulador.credito_api;

public class SimulacaoRequestDTO {

    private String nome;
    private int idade;
    private int scoreCredito;
    private double rendaMensal;
    private double valorSolicitado;
    private int prazoMeses;
    private boolean possuiRestricao;

    public SimulacaoRequestDTO(){}

    public SimulacaoRequestDTO(String nome, int idade, int scoreCredito, double rendaMensal, double valorSolicitado, int prazoMeses, boolean possuiRestricao ) {

        this.nome = nome;
        this.idade = idade;
        this.scoreCredito = scoreCredito;
        this.rendaMensal = rendaMensal;
        this.valorSolicitado = valorSolicitado;
        this.prazoMeses = prazoMeses;
        this.possuiRestricao = possuiRestricao;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }
    public int getScoreCredito() {
        return scoreCredito;
    }

    public double getRendaMensal() {
        return rendaMensal;
    }
    public double getValorSolicitado() {
        return valorSolicitado;
    }

    public int getPrazoMeses() {
        return prazoMeses;
    }

    public boolean isPossuiRestricao() {
        return possuiRestricao;
    }
    

   

    
}
