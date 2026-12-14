# CineReview

Sistema web acadêmico da UC 14 para cadastro de filmes assistidos e registro de análises.

## Requisitos atendidos
- Model `Filme`: id, título, sinopse, gênero e ano de lançamento.
- Model `Analise`: id, filme associado, texto da análise e nota de 0 a 10.
- Controladores Spring MVC para cadastrar filmes, consultar detalhes e adicionar análises.
- Páginas Thymeleaf para cadastro, catálogo, detalhes e análises.
- Armazenamento exclusivamente em memória, sem banco de dados.

## Tecnologias
Java 17, Spring Boot 3.5.7, Spring MVC, Thymeleaf, Bean Validation e Maven.

## Executar no NetBeans
1. Baixe ou clone o repositório.
2. No NetBeans, use **File > Open Project** e selecione a pasta `cinereview`.
3. Aguarde o Maven baixar as dependências.
4. Execute `CineReviewApplication`.
5. Acesse http://localhost:8080.

No terminal: `mvn spring-boot:run`. Testes: `mvn test`.

## Armazenamento
Os registros ficam em coleções Java na memória durante a execução e são perdidos ao reiniciar a aplicação, conforme solicitado na atividade.

## Estrutura
- `model`: entidades Filme e Analise.
- `service`: regras de negócio e armazenamento em memória.
- `controller`: requisições HTTP Spring MVC.
- `templates`: páginas Thymeleaf.
- `static/css`: estilos.
- `test`: testes unitários.
