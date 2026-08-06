package com.simulador.credito_api;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class SimulacaoController {

    private final AnalisadorDeRiscoService analisadorDeRiscoService;

    public SimulacaoController (AnalisadorDeRiscoService analisadorDeRiscoService) {

        this.analisadorDeRiscoService = analisadorDeRiscoService;
    }

    @PostMapping("/simulacoes")
    public SimulacaoResponseDTO simular(@RequestBody SimulacaoRequestDTO dto) {

       Cliente cliente = new Cliente(
            dto.getNome(),
            dto.getIdade(),
            dto.getScoreCredito(),
            dto.getRendaMensal(),
            dto.isPossuiRestricao()
       );

       SolicitacaoCredito solicitacao = new SolicitacaoCredito(
            cliente,
            dto.getValorSolicitado(),
            dto.getPrazoMeses()
       );

       ResultadoAnalise resultado = analisadorDeRiscoService.simular(cliente, solicitacao);

       return new SimulacaoResponseDTO(
            resultado.getId(),
            resultado.getSolicitacaoCredito().getCliente().getNome(),
            resultado.isAprovado(),
            resultado.getTaxaJuros(),
            resultado.getMotivo()
        );


       
    }
    
    
}
