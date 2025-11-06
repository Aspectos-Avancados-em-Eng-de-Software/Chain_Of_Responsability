# Implementação do Padrão de Projeto: Chain of Responsibility

O Padrão Chain of Responsibility (Cadeia de Responsabilidade) é um padrão de projeto comportamental que permite que você passe requisições sequencialmente por uma cadeia de manipuladores. Cada manipulador decide se processa a requisição ou a passa para o próximo manipulador na cadeia.

Este padrão é ideal para cenários onde uma requisição pode ser tratada por mais de um objeto, mas você não sabe qual deles será o responsável. Ele desacopla o remetente da requisição dos seus possíveis receptores.

## Cenário Aplicado: Sistema de Pedidos
Para esta implementação, foi escolhido o cenário de um Sistema de Processamento de Pedidos de Compra, onde um pedido precisa ser direcionado ao setor correto (Estoque, Financeiro ou Expedição) para ser processado.

Os componentes principais do padrão, adaptados ao cenário, são:
- **Requisição (Pedido):**  O objeto que contém os dados e o tipo de requisição a ser processada
- **Interface/Classe Abstrata do Manipulador (Processador):** Define a interface comum para todos os manipuladores (handlers) e contém a lógica para passar a requisição adiante na cadeia
- **Manipuladores Concretos (ProcessadorEstoque, ProcessadorFinanceiro, ProcessadorExpedicao):** Implementam a lógica de processamento específica para cada tipo de pedido que podem tratar
- **Tipo de Requisição (TipoPedido):** Define o tipo específico do pedido (e.g., Estoque, Financeiro, Expedicao)

### Estrutura do Projeto
O projeto foi organizado utilizando a estrutura padrão do Maven.

```
├──pom.xml
└──src/
    ├── main/java/padroescomportamentais/chainofresponsability/
    │   └── Pedido.java                     
    │   └── TipoPedido.java                 
    │   └── TipoPedidoEstoque.java         
    │   └── TipoPedidoFinanceiro.java      
    │   └── TipoPedidoExpedicao.java         
    │   └── Processador.java               
    │   └── ProcessadorEstoque.java        
    │   └── ProcessadorFinanceiro.java      
    │   └── ProcessadorExpedicao.java              
    └── test/java/padroescomportamentais/chainofresponsability/
        └── PedidoTest.java  
```

### Diagrama
![Diagrama ChainOfResponsibility](diagrama_ChainOfResponsibility.png)

### Tecnologias Utilizadas
- Java 11: Linguagem de programação principal.
- Maven 3.8+: Ferramenta de automação de build e gerenciamento de dependências.
- JUnit 5: Framework para a escrita e execução de testes unitários