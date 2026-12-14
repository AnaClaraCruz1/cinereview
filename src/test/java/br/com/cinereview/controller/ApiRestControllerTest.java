package br.com.cinereview.controller;

import br.com.cinereview.model.Filme;
import br.com.cinereview.repository.AnaliseRepository;
import br.com.cinereview.repository.FilmeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ApiRestControllerTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private FilmeRepository filmes;
    @Autowired private AnaliseRepository analises;

    @BeforeEach
    void limparBanco() {
        analises.deleteAll();
        filmes.deleteAll();
    }

    @Test
    void deveExecutarCrudCompletoDeFilmes() throws Exception {
        String filmeJson = """
                {
                  "titulo": "Central do Brasil",
                  "sinopse": "Uma viagem emocionante.",
                  "genero": "Drama",
                  "anoLancamento": 1998
                }
                """;

        mockMvc.perform(post("/api/filmes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(filmeJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.titulo").value("Central do Brasil"));

        Long id = filmes.findAll().get(0).getId();

        mockMvc.perform(get("/api/filmes/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.genero").value("Drama"));

        String atualizado = """
                {
                  "titulo": "Central do Brasil - edição",
                  "sinopse": "Sinopse atualizada.",
                  "genero": "Drama",
                  "anoLancamento": 1998
                }
                """;

        mockMvc.perform(put("/api/filmes/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(atualizado))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Central do Brasil - edição"));

        mockMvc.perform(get("/api/filmes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].titulo").value("Central do Brasil - edição"));

        mockMvc.perform(delete("/api/filmes/{id}", id))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/filmes/{id}", id))
                .andExpect(status().isNotFound());
    }

    @Test
    void deveExecutarCrudCompletoDeAnalises() throws Exception {
        Filme filme = filmes.save(new Filme(null, "O Auto da Compadecida",
                "Comédia brasileira.", "Comédia", 2000));

        String analiseJson = """
                {
                  "analise": "Filme divertido e marcante.",
                  "nota": 9.0
                }
                """;

        mockMvc.perform(post("/api/filmes/{filmeId}/analises", filme.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(analiseJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.analise").value("Filme divertido e marcante."))
                .andExpect(jsonPath("$.nota").value(9.0));

        Long id = analises.findAll().get(0).getId();

        mockMvc.perform(get("/api/analises/{id}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nota").value(9.0));

        mockMvc.perform(get("/api/analises"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].analise").value("Filme divertido e marcante."))
                .andExpect(jsonPath("$[0].filmeId").value(filme.getId()));

        mockMvc.perform(get("/api/filmes/{filmeId}/analises", filme.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nota").value(9.0));

        String atualizada = """
                {
                  "analise": "Reavaliação após assistir novamente.",
                  "nota": 8.5
                }
                """;

        mockMvc.perform(put("/api/analises/{id}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(atualizada))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.analise").value("Reavaliação após assistir novamente."))
                .andExpect(jsonPath("$.nota").value(8.5));

        mockMvc.perform(delete("/api/analises/{id}", id))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/analises/{id}", id))
                .andExpect(status().isNotFound());
    }

    @Test
    void deveRejeitarDadosInvalidosNaApi() throws Exception {
        String invalido = """
                {
                  "titulo": "",
                  "sinopse": "",
                  "genero": "",
                  "anoLancamento": 1700
                }
                """;

        mockMvc.perform(post("/api/filmes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalido))
                .andExpect(status().isBadRequest());
    }
}
