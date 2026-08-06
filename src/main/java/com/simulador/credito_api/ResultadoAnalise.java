package com.simulador.credito_api;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class ResultadoAnalise {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    private SolicitacaoCredito solicitacaoCredito;

    private boolean aprovado;
    private Double taxaJuros;
    private String motivo;

    public ResultadoAnalise() {}

    public ResultadoAnalise(SolicitacaoCredito solicitacaoCredito, boolean aprovado, Double taxaJuros, String motivo) {

        this.solicitacaoCredito = solicitacaoCredito;
        this.aprovado = aprovado;
        this.taxaJuros = taxaJuros;
        this.motivo = motivo;
    }

    public Long getId() {
        return id;
    }

    public SolicitacaoCredito getSolicitacaoCredito() {
        return solicitacaoCredito;
    }

    public boolean isAprovado() {
        return aprovado;
    }

    public Double getTaxaJuros() {
        return taxaJuros;
    }

    public String getMotivo() {
        return motivo;
    }
    
}
