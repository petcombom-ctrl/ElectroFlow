# Etapa 4 – Implementação de lógica e acesso a dados

## Escopo implementado nesta versão

Esta versão dá continuidade ao ElectroFlow e substitui a consulta e a venda demonstrativas por operações persistentes no MySQL.

### Banco de dados
- Script `database/electroflow.sql` para criação do schema `electroflow`.
- Tabelas de usuários, clientes, fornecedores, produtos, vendas e itens de venda.
- Registros iniciais para autenticação e testes de cadastros, estoque e vendas.
- Chaves estrangeiras e restrições para integridade dos dados.

### Aplicação Java
- Conexão JDBC parametrizada por variáveis de ambiente.
- Autenticação de usuário ativo e verificação de senha com PBKDF2-HMAC-SHA256.
- Consultas parametrizadas com `PreparedStatement`.
- Cadastro, edição e inativação de produtos.
- Cadastro, edição e exclusão de clientes e fornecedores.
- Consulta e entrada de estoque.
- Registro de venda com cliente opcional e forma de pagamento.
- Transação de banco para registrar venda, item e baixa do estoque atomicamente.
- Consulta ao histórico de vendas.

## Decisões e limites desta entrega

- Uma venda registra um produto por operação; o carrinho com múltiplos produtos não foi incluído nesta versão.
- O produto é inativado logicamente para preservar o histórico de vendas.
- A exclusão de cliente vinculado a venda é impedida pela integridade referencial do banco.
- O login inicial é demonstrativo e deve ter sua senha alterada em um ambiente real.
- A conexão com um servidor MySQL real depende das credenciais e da configuração local do ambiente de execução.

## Testes funcionais realizados no ambiente de execução

Após a configuração local do banco e a execução da aplicação, foram realizados testes práticos nos módulos principais. Os resultados observados foram:

| Módulo/operação | Resultado observado |
|---|---|
| Produtos | Consulta e edição de produto realizadas. |
| Clientes | Cadastro e edição refletidos na listagem. |
| Fornecedores | Cadastro e edição refletidos na listagem. |
| Estoque | Consulta dos produtos e quantidades disponível. |
| Vendas | Venda nº 1 registrada com confirmação do sistema. |
| Baixa de estoque | A venda de uma unidade do Smartphone X 128 GB reduziu o estoque de 10 para 9. |
| Histórico | A venda nº 1 foi exibida com data, vendedor, cliente, pagamento PIX, total de R$ 1.499,90 e item vendido. |

### Observação de uso na edição de preço

Durante o teste de edição de produto, foi observado que, para substituir o preço, é necessário apagar todo o conteúdo já existente no campo antes de informar o novo valor. O procedimento permitiu concluir a edição. A observação é registrada como orientação de uso, sem alteração adicional no código nesta etapa.

### Limites da validação

Os resultados acima correspondem aos testes realizados no ambiente utilizado. Não representam garantia de funcionamento em qualquer computador, pois a conexão depende da versão do MySQL, do driver JDBC e das credenciais locais. A venda validada registra um produto por operação; carrinho com vários produtos permanece como evolução futura.
