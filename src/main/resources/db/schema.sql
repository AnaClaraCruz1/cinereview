CREATE DATABASE IF NOT EXISTS cinereview
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE cinereview;

CREATE TABLE IF NOT EXISTS filmes (
    id BIGINT NOT NULL AUTO_INCREMENT,
    titulo VARCHAR(120) NOT NULL,
    sinopse VARCHAR(2000) NOT NULL,
    genero VARCHAR(60) NOT NULL,
    ano_lancamento INT NOT NULL,
    PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS analises (
    id BIGINT NOT NULL AUTO_INCREMENT,
    filme_id BIGINT NOT NULL,
    analise VARCHAR(3000) NOT NULL,
    nota DOUBLE NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_analises_filmes
        FOREIGN KEY (filme_id) REFERENCES filmes(id)
        ON DELETE CASCADE
) ENGINE=InnoDB;
