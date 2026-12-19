# CineReview

Aplicação web desenvolvida para a UC 14. O sistema permite cadastrar filmes assistidos, registrar análises e consultar as avaliações. Reúne uma API REST, persistência em MySQL e uma interface web construída com Spring MVC e Thymeleaf.

## Funcionalidades

- Cadastro, consulta, atualização e exclusão de filmes.
- Cadastro, consulta, atualização e exclusão de análises.
- Associação das análises aos respectivos filmes.
- Catálogo web com busca por título e filtro por gênero.
- Painel de gerenciamento em `/gerenciar`, integrado à API REST por JavaScript e jQuery.
- Alternância entre tema claro e tema escuro em todas as páginas.
- Preferência de tema armazenada em cookie por até um ano, mantendo a escolha ao navegar e retornar ao sistema.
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

O script SQL para criar o banco e as tabelas está em:

`src/main/resources/db/schema.sql`

Para preparar o banco:

1. Inicie o serviço do MySQL.
2. Abra o MySQL Workbench e conecte-se ao servidor.
3. Abra o arquivo `src/main/resources/db/schema.sql` e execute o script.
4. O script cria o banco `cinereview`, as tabelas `filmes` e `analises` e a chave estrangeira que relaciona cada análise a um filme.

A aplicação utiliza o Hibernate com `spring.jpa.hibernate.ddl-auto=update`, que atualiza a estrutura das tabelas durante a inicialização. O script SQL permanece no projeto para permitir a criação explícita do banco.

### Configuração da conexão

As configurações ficam em `src/main/resources/application.properties`. Por padrão, a aplicação utiliza o banco `cinereview` no MySQL local, com o usuário `root` e senha vazia.

Se necessário, configure as variáveis de ambiente:

- `CINEREVIEW_DB_URL`: endereço de conexão com o banco.
- `MEDSINC_DB_USER`: usuário do MySQL (padrão: `root`).
- `MEDSINC_DB_PASSWORD`: senha do usuário (padrão: vazia).

## Como abrir e executar no NetBeans

1. Extraia o ZIP do projeto para uma pasta do computador.
2. Abra o NetBeans e selecione **File > Open Project**.
3. Escolha a pasta do CineReview que contém o arquivo `pom.xml`.
4. Aguarde o NetBeans reconhecer o projeto e resolver as dependências.
5. Selecione o projeto CineReview e clique em **Run Project** (ou use o botão verde **Run**).
6. Aguarde a inicialização do Spring Boot e acesse [http://localhost:8080](http://localhost:8080).

O painel integrado à API está disponível em [http://localhost:8080/gerenciar](http://localhost:8080/gerenciar).

Antes de iniciar, confirme que o MySQL está em execução e que o banco foi criado pelo script SQL. Para encerrar, utilize o botão **Stop** na janela **Output** do NetBeans.

## Alternância de tema

O botão **Tema claro/Tema escuro**, disponível no cabeçalho das páginas, alterna a aparência do sistema. A escolha é gravada no cookie `tema`, com validade de um ano e escopo para o site. Ao abrir outra página ou atualizar o navegador, o JavaScript lê o cookie e aplica a preferência salva. Se ainda não existir uma escolha, o sistema inicia no tema claro.

Para conferir o cookie no navegador, abra as ferramentas de desenvolvedor (F12), acesse **Application > Storage > Cookies** (no Chrome) e localize o cookie `tema`. O valor esperado é `claro` ou `escuro`.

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

A nota deve estar entre 0 e 10. As operações de criação retornam HTTP 201; consultas e atualizações bem-sucedidas retornam HTTP 200; exclusões bem-sucedidas retornam HTTP 204. Quando aplicável, recursos inexistentes retornam HTTP 404 e dados inválidos retornam HTTP 400.

## Coleção do Postman

A coleção utilizada para testar a API está em `postman/CineReview-API.postman_collection.json`. Importe o arquivo pelo botão **Import** do Postman, inicie o MySQL e a aplicação e execute as requisições. Recomenda-se realizar as exclusões por último, pois excluir um filme também remove as análises vinculadas.

## Testes e geração do WAR

Os testes automatizados utilizam o banco H2 isolado e não dependem de conexão com o MySQL. Na pasta que contém o `pom.xml`, execute:

```bash
mvn clean verify
```

O projeto está configurado para gerar um arquivo WAR. Após a compilação, o pacote será criado em:

`target/cinereview.war`

O WAR pode ser implantado em um servidor compatível com Servlet 6.0, como Apache Tomcat 10.1. Para executar o pacote em um servidor, configure também as variáveis de conexão com o MySQL no ambiente de implantação. O WAR gerado pelo Spring Boot também é executável com `java -jar target/cinereview.war`.

## Organização dos arquivos

- `src/main/java/.../model`: entidades Filme e Analise.
- `src/main/java/.../repository`: repositórios de acesso aos dados.
- `src/main/java/.../service`: regras de negócio e operações de persistência.
- `src/main/java/.../controller`: controladores das páginas web e da API REST.
- `src/main/resources/db/schema.sql`: script SQL de criação do banco e das tabelas.
- `src/main/resources/templates`: páginas da aplicação.
- `src/main/resources/static/css`: folha de estilos dos temas claro e escuro.
- `src/main/resources/static/js`: scripts de interação, tema e integração com a API.
- `src/test`: testes automatizados.
- `postman`: coleção de requisições para testar a API.
