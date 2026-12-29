# Relatório de testes funcionais – ElectroFlow

## Objetivo
Registrar os testes práticos realizados na aplicação desktop ElectroFlow integrada ao MySQL.

## Resultados observados

| Área | Verificação | Resultado |
|---|---|---|
| Produtos | Consulta e edição de produto | Concluído |
| Clientes | Cadastro e edição | Concluído |
| Fornecedores | Cadastro e edição | Concluído |
| Estoque | Consulta das quantidades | Concluído |
| Vendas | Registro de venda com PIX | Concluído |
| Estoque após venda | Baixa de uma unidade | Concluído |
| Histórico | Consulta da venda registrada | Concluído |

## Caso de venda validado

- Identificador da venda: 1
- Produto: Smartphone X 128 GB
- Quantidade: 1 unidade
- Total exibido: R$ 1.499,90
- Forma de pagamento: PIX
- Cliente: consumidor não identificado
- Estoque antes da venda: 10 unidades
- Estoque após a venda: 9 unidades
- Registro localizado na aba Histórico.

## Observação de uso

Na edição do preço de um produto, apagar todo o conteúdo atual do campo antes de digitar o novo valor. O procedimento foi suficiente para concluir a edição durante os testes. Não foi realizada alteração adicional no código por causa dessa observação.

## Escopo e ressalvas

Este relatório registra os resultados observados no ambiente utilizado. A execução em outro computador depende da instalação do JDK, NetBeans, MySQL, driver JDBC e configuração das credenciais locais. A versão testada registra um produto por venda.
