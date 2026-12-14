package br.com.cinereview.controller;

import br.com.cinereview.model.Filme;
import br.com.cinereview.repository.AnaliseRepository;
import br.com.cinereview.repository.FilmeRepository;
import br.com.cinereview.service.AnaliseService;
import br.com.cinereview.service.FilmeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class FluxoAplicacaoTest {

    @Autowired private MockMvc mockMvc;
    @Autowired private FilmeService filmes;
    @Autowired private AnaliseService analises;
    @Autowired private FilmeRepository filmeRepository;
    @Autowired private AnaliseRepository analiseRepository;

    @BeforeEach
    void limparBanco() {
        analiseRepository.deleteAll();
        filmeRepository.deleteAll();
    }

    @Test
    void deveCadastrarFilmeERedirecionarParaCatalogo() throws Exception {
        mockMvc.perform(post("/filmes")
                        .param("titulo", "Filme de teste web")
                        .param("sinopse", "Sinopse usada no teste de integração.")
                        .param("genero", "Drama")
                        .param("anoLancamento", "2020"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));
        assertEquals(1, filmes.buscar("Filme de teste web", "").size());
    }

    @Test
    void deveManterFormularioQuandoCadastroDeFilmeForInvalido() throws Exception {
        mockMvc.perform(post("/filmes")
                        .param("titulo", "")
                        .param("sinopse", "")
                        .param("genero", "")
                        .param("anoLancamento", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("filmes/formulario"));
    }

    @Test
    void deveRedirecionarQuandoFilmeNaoExistir() throws Exception {
        mockMvc.perform(get("/filmes/999999999"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/"));
    }

    @Test
    void deveRegistrarAnaliseEVoltarParaDetalhes() throws Exception {
        Filme filme = filmes.salvar(new Filme(null, "Filme para análise web", "Sinopse de teste.", "Drama", 2021));
        mockMvc.perform(post("/filmes/{id}/analises", filme.getId())
                        .param("analise", "Uma análise válida para o teste.")
                        .param("nota", "8.5"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/filmes/" + filme.getId()));
        assertEquals(1, analises.listar(filme.getId()).size());
        assertEquals(8.5, analises.media(filme.getId()), 0.001);
    }

    @Test
    void deveManterDetalhesQuandoAnaliseForInvalida() throws Exception {
        Filme filme = filmes.salvar(new Filme(null, "Filme para validação web", "Sinopse de teste.", "Drama", 2022));
        mockMvc.perform(post("/filmes/{id}/analises", filme.getId())
                        .param("analise", "")
                        .param("nota", "11"))
                .andExpect(status().isOk())
                .andExpect(view().name("filmes/detalhes"));
        assertEquals(0, analises.listar(filme.getId()).size());
    }
}
