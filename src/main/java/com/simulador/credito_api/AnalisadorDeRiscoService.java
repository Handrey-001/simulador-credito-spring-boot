package com.simulador.credito_api;

import org.springframework.stereotype.Service;


@Service
public class AnalisadorDeRiscoService {
    private final ClienteRepository clienteRepository;
    private final SolicitacaoCreditoRepository solicitacaoCreditoRepository;
    private final ResultadoAnaliseRepository resultadoAnaliseRepository;

    public AnalisadorDeRiscoService(ClienteRepository clienteRepository, SolicitacaoCreditoRepository solicitacaoCreditoRepository, ResultadoAnaliseRepository resultadoAnaliseRepository) {

        this.clienteRepository = clienteRepository;
        this.solicitacaoCreditoRepository = solicitacaoCreditoRepository;
        this.resultadoAnaliseRepository = resultadoAnaliseRepository;
    }

    public ResultadoAnalise analisar(SolicitacaoCredito solicitacao) {

        if (solicitacao.getCliente().getIdade() < 18) {
            return new ResultadoAnalise(solicitacao, false, 0.0, "Reprovado: Cliente menor de idade"  );
        }
        
        if (solicitacao.getCliente().isPossuiRestricao()) {
             return new ResultadoAnalise(solicitacao, false, 0.0, "Reprovado: Cliente possui restrição no nome");
        }

        if (solicitacao.getCliente().getScoreCredito() < 400) {

            return new ResultadoAnalise(solicitacao, false, 0.0, "Reprovado: Score de crédito insuficiente");
        }

        double parcela = solicitacao.getValorSolicitado() / solicitacao.getPrazoMeses();
        double limiteComprometimento = solicitacao.getCliente().getRendaMensal() * 0.30;

        if (parcela > limiteComprometimento) {
            return new ResultadoAnalise(solicitacao, false, 0.0, "Reprovado: Comprometimento de renda muito alto");
        }

        if (solicitacao.getCliente().getScoreCredito() > 700) {

            return new ResultadoAnalise(solicitacao, true, 0.02, "Aprovado com taxa reduzida");
        } else {
            return new ResultadoAnalise(solicitacao, true, 0.04, "Aprovado com taxa padrão");
        }
    }

    public ResultadoAnalise simular(Cliente cliente, SolicitacaoCredito solicitacao) {
        
        Cliente clienteSalvo = clienteRepository.save(cliente);
        solicitacao.setCliente(clienteSalvo);

        SolicitacaoCredito solicitacaoSava = solicitacaoCreditoRepository.save(solicitacao);
        ResultadoAnalise resultado = this.analisar(solicitacaoSava);

        ResultadoAnalise resultadoSalvo = resultadoAnaliseRepository.save(resultado);
        return resultadoSalvo;
    }
}
