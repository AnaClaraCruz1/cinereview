package br.com.cinereview.service;

import br.com.cinereview.model.Analise;
import br.com.cinereview.model.Filme;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AnaliseServiceTest {

    @Test
    void deveAssociarVariasAnalisesECalcularMedia() {
        AnaliseService service = new AnaliseService();
        Filme filme = new Filme(1L, "Central do Brasil", "Sinopse", "Drama", 1998);

        service.salvar(filme, new Analise(null, null, "Ótimo", 9.0));
        service.salvar(filme, new Analise(null, null, "Muito bom", 7.0));

        assertEquals(2, service.listar(filme.getId()).size());
        assertEquals(filme, service.listar(filme.getId()).get(0).getFilme());
        assertEquals(8.0, service.media(filme.getId()), 0.001);
    }

    @Test
    void deveRetornarMediaZeroEListaVaziaSemAnalises() {
        AnaliseService service = new AnaliseService();

        assertTrue(service.listar(10L).isEmpty());
        assertEquals(0.0, service.media(10L), 0.001);
    }
}
