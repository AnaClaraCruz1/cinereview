package br.com.cinereview.controller;

import br.com.cinereview.model.Analise;
import br.com.cinereview.model.Filme;
import br.com.cinereview.service.AnaliseService;
import br.com.cinereview.service.FilmeService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api")
public class AnaliseRestController {

    private final FilmeService filmes;
    private final AnaliseService analises;

    public AnaliseRestController(FilmeService filmes, AnaliseService analises) {
        this.filmes = filmes;
        this.analises = analises;
    }

    @GetMapping("/analises")
    public List<Analise> listarTodas() {
        return analises.listarTodas();
    }

    @GetMapping("/filmes/{filmeId}/analises")
    public List<Analise> listarPorFilme(@PathVariable Long filmeId) {
        verificarFilme(filmeId);
        return analises.listar(filmeId);
    }

    @GetMapping("/analises/{id}")
    public Analise buscar(@PathVariable Long id) {
        return analises.buscar(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Análise não encontrada."));
    }

    @PostMapping("/filmes/{filmeId}/analises")
    public ResponseEntity<Analise> cadastrar(@PathVariable Long filmeId,
                                             @Valid @RequestBody Analise analise) {
        Filme filme = verificarFilme(filmeId);
        analise.setId(null);
        Analise salva = analises.salvar(filme, analise);
        return ResponseEntity.created(URI.create("/api/analises/" + salva.getId())).body(salva);
    }

    @PutMapping("/analises/{id}")
    public Analise atualizar(@PathVariable Long id, @Valid @RequestBody Analise dados) {
        Analise existente = analises.buscar(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Análise não encontrada."));
        existente.setAnalise(dados.getAnalise());
        existente.setNota(dados.getNota());
        return analises.salvar(existente);
    }

    @DeleteMapping("/analises/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (analises.buscar(id).isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Análise não encontrada.");
        }
        analises.excluir(id);
        return ResponseEntity.noContent().build();
    }

    private Filme verificarFilme(Long id) {
        return filmes.buscar(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Filme não encontrado."));
    }
}
