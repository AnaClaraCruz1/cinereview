package br.com.cinereview.service;

import br.com.cinereview.model.Analise;
import br.com.cinereview.model.Filme;
import br.com.cinereview.repository.AnaliseRepository;
import br.com.cinereview.repository.FilmeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class AnaliseServiceTest {

    @Autowired private AnaliseService service;
    @Autowired private FilmeRepository filmes;
    @Autowired private AnaliseRepository analises;

    @BeforeEach
    void limparBanco() {
        analises.deleteAll();
        filmes.deleteAll();
    }

    @Test
    void deveAssociarVariasAnalisesECalcularMedia() {
        Filme filme = filmes.save(new Filme(null, "Central do Brasil", "Sinopse", "Drama", 1998));
        service.salvar(filme, new Analise(null, null, "Ótimo", 9.0));
        service.salvar(filme, new Analise(null, null, "Muito bom", 7.0));

        assertEquals(2, service.listar(filme.getId()).size());
        assertEquals(8.0, service.media(filme.getId()), 0.001);
    }

    @Test
    void deveRetornarMediaZeroEListaVaziaSemAnalises() {
        assertTrue(service.listar(10L).isEmpty());
        assertEquals(0.0, service.media(10L), 0.001);
    }
}
