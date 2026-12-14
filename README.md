# CineReview

Aplicação web acadêmica da UC 14 para cadastrar filmes assistidos e registrar análises sobre cada filme.

## Requisitos da atividade

- **Filme:** id, título, sinopse, gênero e ano de lançamento.
- **Análise:** id, filme associado, texto da análise e nota.
- Cadastro e listagem de filmes.
- Página de detalhes com os dados do filme e suas análises.
- Formulário para adicionar análises a um filme.
- Controladores Spring MVC e páginas HTML com Thymeleaf.
- Armazenamento exclusivamente em memória, sem banco de dados.

A nota das análises é numérica, de 0 a 10. Os registros são mantidos apenas enquanto a aplicação está em execução e são apagados ao reiniciá-la, conforme o escopo da atividade.

## Tecnologias

- Java 17
- Spring Boot 3.5.7
- Spring MVC
- Thymeleaf
- Jakarta Bean Validation
- Maven
- JUnit 5 e Spring Boot Test

## Abrir e executar no NetBeans

1. Baixe o ZIP do repositório ou clone o projeto.
2. No NetBeans, selecione **File > Open Project** e escolha a pasta que contém o arquivo `pom.xml`.
3. Aguarde o NetBeans resolver e baixar as dependências Maven.
4. No painel **Projects**, expanda **Source Packages** e localize a classe principal `CineReviewApplication.java`.
5. Clique com o botão direito nessa classe e selecione **Run File**. O NetBeans iniciará a aplicação Spring Boot.
6. Quando o Spring Boot indicar que o Tomcat iniciou na porta 8080, acesse [http://localhost:8080](http://localhost:8080).

Também é possível executar pelo terminal, na pasta do projeto:

```bash
mvn spring-boot:run
```

Para encerrar a aplicação, use o botão **Stop** na janela Output do NetBeans ou pressione `Ctrl+C` no terminal.

## Executar os testes

Na pasta que contém o `pom.xml`, execute:

```bash
mvn clean verify
```

O comando compila a aplicação e executa os testes automatizados. O GitHub Actions também executa essa verificação a cada push e pull request direcionado à branch `main`.

## Organização do projeto

- `model`: classes Filme e Analise e suas validações.
- `service`: regras de negócio e armazenamento em memória.
- `controller`: rotas HTTP e fluxo das páginas.
- `templates`: páginas Thymeleaf.
- `static/css`: estilos da aplicação.
- `test`: testes unitários e testes dos fluxos web.

## Observação sobre o armazenamento

Este projeto não utiliza banco de dados. Filmes e análises são guardados em coleções Java na memória. Por isso, os dados desaparecem quando a aplicação é encerrada ou reiniciada. Esse comportamento é intencional e corresponde à proposta inicial da atividade.
