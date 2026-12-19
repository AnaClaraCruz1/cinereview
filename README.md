# CineReview

Aplicação desenvolvida para a UC 14, com o objetivo de cadastrar filmes assistidos e registrar análises. O sistema reúne uma API REST, persistência em banco de dados MySQL e uma interface web que consome os serviços da própria API.

## Funcionalidades

- Cadastro, consulta, atualização e exclusão de filmes.
- Cadastro, consulta, atualização e exclusão de análises.
- Associação das análises aos respectivos filmes.
- Catálogo web com busca por título e filtro por gênero.
- Painel de gerenciamento em `/gerenciar`, integrado à API REST por JavaScript e jQuery.
- Comunicação com a API usando os métodos GET, POST, PUT e DELETE.
- Validação dos dados enviados.

## Tecnologias utilizadas

- Java 17
- Spring Boot 3.5.7
- Spring MVC, Spring Web e Thymeleaf
- Spring Data JPA e Hibernate
- MySQL 8 ou superior
- Maven
- Jakarta Bean Validation
- JUnit 5, MockMvc e H2 para testes automatizados

## Banco de dados

O projeto inclui o script SQL para criar o banco e as tabelas:

`src/main/resources/db/schema.sql`

Para preparar o banco de dados:

1. Inicie o serviço do MySQL.
2. Abra o MySQL Workbench e conecte-se ao servidor.
3. Abra o arquivo `src/main/resources/db/schema.sql` e execute o script.
4. O script cria o banco `cinereview`, as tabelas `filmes` e `analises` e a chave estrangeira que relaciona cada análise a um filme.

A aplicação utiliza o Hibernate com a opção `spring.jpa.hibernate.ddl-auto=update`, que atualiza a estrutura das tabelas durante a inicialização. Mesmo assim, o script SQL foi mantido no projeto para permitir a criação explícita do banco solicitado na atividade.

### Configuração da conexão

As configurações da conexão ficam em `src/main/resources/application.properties`. Por padrão, a aplicação utiliza o banco `cinereview` no servidor local MySQL, com o usuário `root` e senha vazia.

Se necessário, os valores podem ser definidos por variáveis de ambiente:

- `CINEREVIEW_DB_URL`: endereço de conexão com o banco.
- `MEDSINC_DB_USER`: usuário do MySQL (padrão: `root`).
- `MEDSINC_DB_PASSWORD`: senha do usuário (padrão: vazia).

## Como abrir e executar no NetBeans

1. Extraia o arquivo ZIP do projeto para uma pasta do computador.
2. Abra o NetBeans e selecione **File > Open Project**.
3. Escolha a pasta do CineReview que contém o arquivo `pom.xml`.
4. Aguarde o NetBeans reconhecer o projeto e resolver as dependências.
5. Selecione o projeto CineReview e clique em **Run Project** (ou use o botão verde **Run**).
6. Aguarde a inicialização da aplicação. Quando o Spring Boot indicar que o servidor iniciou, abra o navegador e acesse [http://localhost:8080](http://localhost:8080).

Para acessar o painel integrado à API, utilize [http://localhost:8080/gerenciar](http://localhost:8080/gerenciar).

Antes de iniciar a aplicação, confirme que o MySQL está em execução e que o banco foi criado pelo script SQL. Para encerrar, utilize o botão **Stop** na janela **Output** do NetBeans.

## Endpoints da API REST

A URL base da API é `http://localhost:8080/api`.

### Filmes

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/filmes` | Lista todos os filmes |
| GET | `/filmes/{id}` | Consulta um filme pelo ID |
| POST | `/filmes` | Cadastra um filme |
| PUT | `/filmes/{id}` | Atualiza um filme |
| DELETE | `/filmes/{id}` | Exclui um filme e suas análises vinculadas |

Exemplo de JSON para cadastrar ou atualizar um filme:

```json
{
  "titulo": "Central do Brasil",
  "sinopse": "Uma mulher acompanha um menino em uma viagem pelo Brasil.",
  "genero": "Drama",
  "anoLancamento": 1998
}
```

### Análises

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/analises` | Lista todas as análises |
| GET | `/analises/{id}` | Consulta uma análise pelo ID |
| GET | `/filmes/{filmeId}/analises` | Lista as análises de um filme |
| POST | `/filmes/{filmeId}/analises` | Cadastra uma análise para um filme |
| PUT | `/analises/{id}` | Atualiza o texto e a nota de uma análise |
| DELETE | `/analises/{id}` | Exclui uma análise |

Exemplo de JSON para cadastrar ou atualizar uma análise:

```json
{
  "analise": "Uma história emocionante e muito bem construída.",
  "nota": 9.5
}
```

A nota deve estar entre 0 e 10. As operações de criação retornam HTTP 201; consultas e atualizações bem-sucedidas retornam HTTP 200; e exclusões bem-sucedidas retornam HTTP 204. Quando aplicável, recursos inexistentes retornam HTTP 404 e dados inválidos retornam HTTP 400.

## Coleção do Postman

A coleção utilizada para testar a API está disponível em `postman/CineReview-API.postman_collection.json`. Para utilizá-la, importe o arquivo pelo botão **Import** do Postman, inicie o MySQL e a aplicação e execute as requisições. Recomenda-se realizar as exclusões por último, pois a exclusão de um filme também remove as análises vinculadas.

## Testes automatizados

Os testes automatizados utilizam o banco H2 isolado e não dependem de uma conexão com o MySQL. Para executá-los, abra um terminal na pasta do projeto e rode:

```bash
mvn clean verify
```

## Organização dos arquivos

- `src/main/java/.../model`: entidades Filme e Analise.
- `src/main/java/.../repository`: repositórios de acesso aos dados.
- `src/main/java/.../service`: regras de negócio e operações de persistência.
- `src/main/java/.../controller`: controladores das páginas web e da API REST.
- `src/main/resources/db/schema.sql`: script SQL de criação do banco e das tabelas.
- `src/main/resources/templates`: páginas da aplicação.
- `src/main/resources/static`: arquivos CSS e JavaScript, incluindo a integração com jQuery.
- `src/test`: testes automatizados.
- `postman`: coleção de requisições para testar a API.
