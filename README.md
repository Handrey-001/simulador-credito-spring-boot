# CréditoSimul - Simulador de Análise de Crédito e Risco Financeiro (Spring Boot)

API REST desenvolvida em **Java + Spring Boot**, com persistência em banco de dados e frontend integrado, para simular a análise de crédito de um cliente com base em regras de negócio inspiradas em processos reais de instituições financeiras.

Este projeto é a evolução da [versão em Java puro](https://github.com/Handrey-001/simulador-analise-credito), migrada para uma arquitetura REST/MVC profissional.

## Funcionalidades

- API REST para simulação de crédito (`POST /simulacoes`)
- Persistência do histórico de simulações em banco de dados (H2, em memória)
- Cálculo automático de aprovação/reprovação e taxa de juros dinâmica
- Frontend web responsivo (HTML + Tailwind CSS + JavaScript) consumindo a API via `fetch`
- Validação de regras de negócio: restrição no nome, idade mínima, score de crédito, comprometimento de renda

## Tecnologias

- Java 25
- Spring Boot (Web, Data JPA)
- Banco de dados H2 (em memória)
- Maven
- HTML, Tailwind CSS (via CDN), JavaScript puro

## Arquitetura

O projeto segue a arquitetura em camadas (MVC/REST):

src/main/java/com/simulador/credito_api/
├── Cliente.java # Entidade JPA

├── SolicitacaoCredito.java # Entidade JPA (relaciona com Cliente)

├── ResultadoAnalise.java # Entidade JPA (relaciona com SolicitacaoCredito)

├── ClienteRepository.java # Repository (Spring Data JPA)

├── SolicitacaoCreditoRepository.java # Repository (Spring Data JPA)

├── ResultadoAnaliseRepository.java # Repository (Spring Data JPA)

├── AnalisadorDeRiscoService.java # Regras de negócio + orquestração

├── SimulacaoController.java # Endpoint REST

├── SimulacaoRequestDTO.java # Dados de entrada da API

└── SimulacaoResponseDTO.java # Dados de saída da API

src/main/resources/
├── static/index.html # Frontend

└── application.properties


## Regras de negócio

1. **Idade mínima**: menores de 18 anos são reprovados automaticamente.
2. **Restrição no nome** → reprovado automaticamente.
3. **Score abaixo de 400** → reprovado.
4. **Comprometimento de renda** → se a parcela (valor solicitado ÷ prazo) ultrapassar 30% da renda mensal, reprovado.
5. **Aprovação com taxa dinâmica**:
   - Score acima de 700 → taxa de 2% ao mês
   - Score entre 400 e 700 → taxa de 4% ao mês

## Como executar

Pré-requisito: JDK instalado (testado com Java 25).

Clone o repositório e, na raiz do projeto, rode:

```bash
./mvnw spring-boot:run
```

A aplicação sobe em `http://localhost:8080`. Acesse essa URL no navegador para usar a interface web, ou envie requisições `POST` diretamente para `http://localhost:8080/simulacoes`.

Exemplo de corpo da requisição (JSON):
```json
{
  "nome": "Maria Silva",
  "idade": 30,
  "scoreCredito": 720,
  "rendaMensal": 4500.00,
  "valorSolicitado": 10000.00,
  "prazoMeses": 24,
  "possuiRestricao": false
}
```

O console do H2 (para inspecionar o banco de dados) fica disponível em `http://localhost:8080/h2-console`.

## Autor

Desenvolvido por [handrey] como projeto de estudo de Java, Spring Boot e arquitetura REST.