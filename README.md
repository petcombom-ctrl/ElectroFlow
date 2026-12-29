# ElectroFlow – Etapa 4 | Java + MySQL

Projeto desktop Java Swing com persistência em MySQL, desenvolvido como continuidade das etapas anteriores do Projeto Integrador.

## Requisitos
- JDK 17 ou superior
- Apache NetBeans com suporte a projetos Maven
- MySQL Server 8.0 ou superior e MySQL Workbench
- Acesso à internet na primeira compilação Maven para baixar o MySQL Connector/J

## 1. Criar e popular o banco
1. Abra o MySQL Workbench e conecte ao servidor local.
2. Abra `database/electroflow.sql`.
3. Execute todo o script.
4. O script cria o schema `electroflow`, as tabelas e registros iniciais para teste.

## 2. Configurar a conexão com db.properties
1. Na pasta principal do projeto (a mesma onde está este README), faça uma cópia de `db.properties.example`.
2. Renomeie a cópia para `db.properties`.
3. Abra `db.properties` em um editor de texto.
4. Mantenha `db.user=root` ou informe o usuário MySQL que será utilizado.
5. Substitua `COLOQUE_SUA_SENHA_AQUI` pela senha da sua instalação MySQL.
6. Salve o arquivo. Não coloque aspas na senha e não compartilhe esse arquivo.

O arquivo `db.properties` é lido automaticamente pelo programa a partir da pasta de execução do projeto. Ele não é incluído no controle de versão, pois contém credenciais locais. Cada computador deve criar seu próprio `db.properties`.

Parâmetros disponíveis:
- `db.url`: endereço JDBC do servidor e do banco.
- `db.user`: usuário do MySQL.
- `db.password`: senha do usuário.

URL padrão: `jdbc:mysql://localhost:3306/electroflow?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Sao_Paulo&characterEncoding=UTF-8`.

## 3. Abrir no NetBeans
1. Extraia o ZIP.
2. No NetBeans, selecione **File > Open Project**.
3. Abra a pasta `ElectroFlow_Etapa4`.
4. Aguarde a resolução da dependência MySQL Connector/J pelo Maven.
5. Execute o projeto (F6).

## Acesso inicial
- E-mail: `admin@electroflow.local`
- Senha: `Admin@123`

A senha inicial é armazenada como hash PBKDF2-HMAC-SHA256 com salt, não em texto simples. Altere a senha inicial para uso fora do ambiente acadêmico.

## Funcionalidades implementadas
- Autenticação de usuário ativo consultando a tabela `usuarios`.
- Consulta e pesquisa de produtos.
- Cadastro, edição e inativação lógica de produtos.
- Cadastro, edição, consulta e exclusão de clientes.
- Cadastro, edição, consulta e exclusão de fornecedores.
- Consulta de estoque e registro de entrada de mercadorias.
- Registro de venda com cliente opcional, forma de pagamento e baixa automática de estoque.
- Transação JDBC para gravar venda, item e atualizar estoque de forma atômica.
- Histórico de vendas consultado no banco.
- Dados iniciais de demonstração no script SQL.

## Organização do código
- `database`: configuração JDBC.
- `dao`: acesso a dados e consultas SQL parametrizadas.
- `security`: hash e validação de senha.
- `view`: telas Swing.
- `model`: classes de domínio reaproveitadas da estrutura anterior.

## Testes funcionais realizados

Os testes foram executados na aplicação conectada ao banco MySQL, com os seguintes resultados observados:

- Cadastro e edição de produtos, clientes e fornecedores: operações realizadas e listagens atualizadas.
- Consulta e entrada de estoque: listagem exibida e operação disponível.
- Venda: venda nº 1 registrada com sucesso, utilizando PIX.
- Atualização de estoque: após a venda de uma unidade do produto “Smartphone X 128 GB”, o estoque passou de 10 para 9 unidades.
- Histórico: a venda nº 1 apareceu na consulta, com vendedor, cliente, forma de pagamento, total e item vendido.

Esses testes validam o fluxo demonstrado no ambiente utilizado. O resultado em outro computador depende da configuração local do MySQL e das credenciais.

## Observação sobre edição de preço

Ao editar o preço de um produto, apague o conteúdo completo do campo de preço antes de digitar o novo valor. Em seguida, informe o valor no formato monetário aceito pelo formulário. Esse procedimento foi observado durante os testes e não impediu a conclusão da edição.

## Observações e limites
- A venda implementada nesta versão registra um produto por operação. A ampliação para carrinho com múltiplos itens pode ser feita em evolução posterior.
- A conexão real depende das configurações locais do MySQL. O projeto precisa ser executado no computador do aluno para validar credenciais e ambiente.
- Não inclua o arquivo `db.properties` com sua senha em repositórios públicos ou no pacote de entrega.
