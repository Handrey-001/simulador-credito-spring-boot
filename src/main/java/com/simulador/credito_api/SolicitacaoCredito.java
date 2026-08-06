package com.simulador.credito_api;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;


@Entity

public class SolicitacaoCredito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Cliente cliente;
    private Double valorSolicitado;
    private Integer prazoMeses;

    public SolicitacaoCredito() {}

    public SolicitacaoCredito(Cliente cliente, Double valorSolicitado, Integer prazoMeses) {

        this.cliente = cliente;
        this.valorSolicitado = valorSolicitado;
        this.prazoMeses = prazoMeses;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Long getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Double getValorSolicitado() {
        return valorSolicitado;
    }

    public Integer getPrazoMeses() {
        return prazoMeses;
    }


    
}
