package com.simulador.credito_api;

import org.springframework.data.jpa.repository.JpaRepository;



public interface SolicitacaoCreditoRepository extends JpaRepository<SolicitacaoCredito, Long> {
    
}
