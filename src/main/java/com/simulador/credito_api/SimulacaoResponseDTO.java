package com.simulador.credito_api;



public class SimulacaoResponseDTO {

    private Long id;
    private String nomeCliente;
    private boolean aprovado;
    private Double taxaJuros;
    private String motivo;
    
    public SimulacaoResponseDTO(){}

    public SimulacaoResponseDTO(Long id, String nomeCliente, boolean aprovado, Double taxaJuros, String motivo) {
        this.id = id;
        this.nomeCliente = nomeCliente;
        this.aprovado = aprovado;
        this.taxaJuros = taxaJuros;
        this.motivo = motivo;
    }

    public Long getId() {
        return id;
    }

    public String getNomeCliente() {
        return nomeCliente;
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
