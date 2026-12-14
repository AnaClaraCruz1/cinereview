# CineReview

Aplicação da UC 14 para cadastrar filmes assistidos e registrar análises. Nesta segunda atividade, o projeto também disponibiliza uma API REST com persistência em MySQL.

## Funcionalidades

- Cadastro, consulta, atualização e exclusão de filmes.
- Cadastro, consulta, atualização e exclusão de análises.
- Associação de cada análise a um filme.
- Interface web com Spring MVC e Thymeleaf.
- API REST com respostas JSON.
- Validação dos dados recebidos.

## Tecnologias

- Java 17
- Spring Boot 3.5.7
- Spring MVC e Spring Web
- Spring Data JPA / Hibernate
- MySQL 8+
- Maven
- Jakarta Bean Validation
- JUnit 5, MockMvc e H2 para testes automatizados

## Banco de dados MySQL

1. Inicie o MySQL Server.
2. Abra o MySQL Workbench e execute o script `src/main/resources/db/schema.sql`.
3. Por padrão, a aplicação utiliza o banco `cinereview`, usuário `root` e senha vazia.
4. Se seu MySQL usar outra senha ou configuração, defina as variáveis de ambiente antes de executar:
   - `CINEREVIEW_DB_URL` (opcional; padrão: `jdbc:mysql://localhost:3306/cinereview`)
   - `CINEREVIEW_DB_USER` (padrão: `root`)
   - `CINEREVIEW_DB_PASSWORD` (senha do seu usuário MySQL)

A aplicação utiliza `spring.jpa.hibernate.ddl-auto=update`, portanto o Hibernate atualiza a estrutura das tabelas durante a inicialização. O script SQL também está incluído para criação explícita do banco e das tabelas.

## Abrir e executar no NetBeans

1. Baixe o ZIP do repositório ou clone o projeto.
2. No NetBeans, selecione **File > Open Project** e escolha a pasta que contém o arquivo `pom.xml`.
3. Aguarde o NetBeans resolver e baixar as dependências Maven.
4. Localize a classe principal `CineReviewApplication.java`.
5. Clique com o botão direito nela e selecione **Run File**.
6. Acesse [http://localhost:8080](http://localhost:8080).

Para encerrar, use o botão **Stop** na janela Output do NetBeans.

## Endpoints REST

A URL base da API é `http://localhost:8080/api`.

### Filmes

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/filmes` | Lista todos os filmes |
| GET | `/filmes/{id}` | Consulta um filme |
| POST | `/filmes` | Cadastra um filme |
| PUT | `/filmes/{id}` | Atualiza um filme |
| DELETE | `/filmes/{id}` | Exclui um filme e suas análises |

Exemplo de corpo JSON para cadastrar ou atualizar um filme:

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
| GET | `/analises/{id}` | Consulta uma análise |
| GET | `/filmes/{filmeId}/analises` | Lista as análises de um filme |
| POST | `/filmes/{filmeId}/analises` | Cadastra uma análise para o filme |
| PUT | `/analises/{id}` | Atualiza o texto e a nota |
| DELETE | `/analises/{id}` | Exclui uma análise |

Exemplo de corpo JSON para cadastrar ou atualizar uma análise:

```json
{
  "analise": "Uma história emocionante e muito bem construída.",
  "nota": 9.5
}
```

A nota deve estar entre 0 e 10. Os endpoints retornam JSON; operações de criação respondem com HTTP 201, consultas e atualizações bem-sucedidas com HTTP 200 e exclusões com HTTP 204. Recursos inexistentes retornam HTTP 404 e dados inválidos retornam HTTP 400.

## Testes com Postman

1. Inicie o MySQL e a aplicação CineReview.
2. No Postman, use **Import** e selecione `postman/CineReview-API.postman_collection.json`.
3. Execute as requisições na ordem apresentada. A coleção guarda automaticamente os IDs do filme e da análise criados para reutilizá-los nas consultas, atualizações e exclusões.
4. Registre capturas de tela das respostas de cada requisição para incluir na entrega da atividade.

## Testes

Os testes automatizados utilizam um banco H2 isolado, sem exigir conexão com o MySQL. Execute na pasta do projeto:

```bash
mvn clean verify
```

Os testes manuais dos endpoints devem ser realizados no Postman. As capturas de tela devem ser guardadas na pasta de evidências da entrega.

## Estrutura

- `model`: entidades Filme e Analise.
- `repository`: repositórios Spring Data JPA.
- `service`: regras de negócio e persistência.
- `controller`: controladores web e REST.
- `resources/db`: script SQL de criação do banco.
- `templates`: páginas Thymeleaf.
- `static/css`: estilos da aplicação.
- `test`: testes automatizados.
