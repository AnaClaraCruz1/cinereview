package br.com.cinereview.service;

import br.com.cinereview.model.Filme;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FilmeServiceTest {

    @Test
    void deveCadastrarEConsultarFilme() {
        FilmeService service = new FilmeService();
        Filme filme = new Filme(null, "Central do Brasil", "Sinopse", "Drama", 1998);

        service.salvar(filme);

        assertNotNull(filme.getId());
        assertEquals("Central do Brasil", service.buscar(filme.getId()).orElseThrow().getTitulo());
        assertEquals(1, service.listar().size());
    }

    @Test
    void deveFiltrarPorTituloEGênero() {
        FilmeService service = new FilmeService();
        service.salvar(new Filme(null, "Central do Brasil", "Sinopse", "Drama", 1998));
        service.salvar(new Filme(null, "O Auto da Compadecida", "Sinopse", "Comédia", 2000));

        assertEquals(1, service.buscar("central", "").size());
        assertEquals(1, service.buscar("", "Comédia").size());
        assertEquals(1, service.buscar("CENTRAL", "drama").size());
    }

    @Test
    void deveRetornarListaVaziaQuandoNaoEncontrarFilme() {
        FilmeService service = new FilmeService();
        service.salvar(new Filme(null, "Central do Brasil", "Sinopse", "Drama", 1998));

        assertTrue(service.buscar("filme inexistente", "").isEmpty());
        assertTrue(service.buscar(999L).isEmpty());
    }
}
