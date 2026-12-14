package br.com.cinereview.controller;

import br.com.cinereview.model.Filme;
import br.com.cinereview.service.FilmeService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/filmes")
public class FilmeRestController {

    private final FilmeService filmes;

    public FilmeRestController(FilmeService filmes) {
        this.filmes = filmes;
    }

    @GetMapping
    public List<Filme> listar() {
        return filmes.listar();
    }

    @GetMapping("/{id}")
    public Filme buscar(@PathVariable Long id) {
        return filmes.buscar(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Filme não encontrado."));
    }

    @PostMapping
    public ResponseEntity<Filme> cadastrar(@Valid @RequestBody Filme filme) {
        filme.setId(null);
        Filme salvo = filmes.salvar(filme);
        return ResponseEntity.created(URI.create("/api/filmes/" + salvo.getId())).body(salvo);
    }

    @PutMapping("/{id}")
    public Filme atualizar(@PathVariable Long id, @Valid @RequestBody Filme dados) {
        Filme existente = filmes.buscar(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Filme não encontrado."));
        existente.setTitulo(dados.getTitulo());
        existente.setSinopse(dados.getSinopse());
        existente.setGenero(dados.getGenero());
        existente.setAnoLancamento(dados.getAnoLancamento());
        return filmes.salvar(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (filmes.buscar(id).isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Filme não encontrado.");
        }
        filmes.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
