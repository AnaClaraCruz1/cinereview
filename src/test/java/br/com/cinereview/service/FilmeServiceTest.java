package br.com.cinereview.service;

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
class FilmeServiceTest {

    @Autowired private FilmeService service;
    @Autowired private FilmeRepository filmes;
    @Autowired private AnaliseRepository analises;

    @BeforeEach
    void limparBanco() {
        analises.deleteAll();
        filmes.deleteAll();
    }

    @Test
    void deveCadastrarEConsultarFilme() {
        Filme filme = service.salvar(new Filme(null, "Central do Brasil", "Sinopse", "Drama", 1998));
        assertNotNull(filme.getId());
        assertEquals("Central do Brasil", service.buscar(filme.getId()).orElseThrow().getTitulo());
        assertEquals(1, service.listar().size());
    }

    @Test
    void deveFiltrarPorTituloEGenero() {
        service.salvar(new Filme(null, "Central do Brasil", "Sinopse", "Drama", 1998));
        service.salvar(new Filme(null, "O Auto da Compadecida", "Sinopse", "Comédia", 2000));
        assertEquals(1, service.buscar("central", "").size());
        assertEquals(1, service.buscar("", "Comédia").size());
        assertEquals(1, service.buscar("CENTRAL", "drama").size());
    }

    @Test
    void deveRetornarListaVaziaQuandoNaoEncontrarFilme() {
        service.salvar(new Filme(null, "Central do Brasil", "Sinopse", "Drama", 1998));
        assertTrue(service.buscar("filme inexistente", "").isEmpty());
        assertTrue(service.buscar(999L).isEmpty());
    }
}
