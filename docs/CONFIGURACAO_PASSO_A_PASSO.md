# Guia de configuração e execução – ElectroFlow Etapa 4

Este guia orienta a preparação do ambiente para executar o projeto no NetBeans com MySQL 8.0.

## 1. Preparar o MySQL

1. Inicie o MySQL Server 8.0.
2. Abra o MySQL Workbench e conecte-se ao servidor local.
3. Abra `database/electroflow.sql`, localizado na pasta principal do projeto.
4. Execute o script SQL completo.
5. Atualize a lista **SCHEMAS** e confirme a criação do banco `electroflow`.

O script cria as tabelas necessárias e insere registros iniciais para permitir os testes acadêmicos.

## 2. Criar o arquivo de configuração

Na pasta principal `ElectroFlow_Etapa4` (a mesma pasta de `pom.xml` e `README.md`):

1. Faça uma cópia de `db.properties.example`.
2. Renomeie a cópia para `db.properties`.
3. Abra o novo arquivo e ajuste as propriedades:

```properties
db.url=jdbc:mysql://localhost:3306/electroflow?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Sao_Paulo&characterEncoding=UTF-8
db.user=root
db.password=SUA_SENHA_DO_MYSQL
```

Substitua `SUA_SENHA_DO_MYSQL` pela senha configurada no seu servidor. Não utilize aspas. Se o usuário ou a porta forem diferentes, ajuste também esses valores.

**Atenção:** `db.properties` é um arquivo local e contém credenciais. Não o publique no GitHub nem o envie junto com a entrega. O projeto inclui `db.properties.example` como modelo. Você deverá criar seu próprio `db.properties` e informar as credenciais do MySQL instalado no seu computador.

## 3. Abrir o projeto no NetBeans

1. Extraia o ZIP.
2. No NetBeans, escolha **File > Open Project**.
3. Selecione a pasta `ElectroFlow_Etapa4`, que contém `pom.xml`.
4. Aguarde o Maven baixar o MySQL Connector/J. Na primeira abertura, pode ser necessária conexão com a internet.
5. Execute `electroflow.Main` ou pressione **F6**.

## 4. Acesso inicial à aplicação

- E-mail: `admin@electroflow.local`
- Senha: `Admin@123`

Essas credenciais são da aplicação ElectroFlow e não substituem as credenciais do MySQL.

## 5. Problemas comuns

| Mensagem/sintoma | Verificação |
|---|---|
| `Configure db.password` | Confirme se `db.properties` está na pasta principal e se `db.password` foi preenchida. |
| `Access denied for user` | Revise usuário e senha do MySQL. |
| Conexão recusada | Confirme se o serviço MySQL está ativo e se a porta está correta. |
| `Unknown database electroflow` | Execute `database/electroflow.sql` no Workbench. |
| Dependência Maven indisponível | Verifique a internet e recarregue o projeto Maven. |

## 6. Cuidados para a entrega

Entregue `db.properties.example`, nunca o arquivo `db.properties` preenchido com sua senha. O `.gitignore` já exclui o arquivo local. Cada ambiente deverá configurar suas próprias credenciais.
