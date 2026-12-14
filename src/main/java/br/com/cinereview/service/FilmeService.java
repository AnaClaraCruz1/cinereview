package br.com.cinereview.service;

import br.com.cinereview.model.Filme;
import br.com.cinereview.repository.FilmeRepository;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class FilmeService {

    private final FilmeRepository repository;

    public FilmeService(FilmeRepository repository) {
        this.repository = repository;
    }

    public Filme salvar(Filme filme) {
        return repository.save(filme);
    }

    @Transactional(readOnly = true)
    public List<Filme> listar() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Filme> buscar(Long id) {
        return repository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Filme> buscar(String termo, String genero) {
        String termoNormalizado = termo == null ? "" : termo.trim().toLowerCase(Locale.ROOT);
        String generoNormalizado = genero == null ? "" : genero.trim();

        return repository.findAll().stream()
                .filter(filme -> termoNormalizado.isEmpty()
                        || filme.getTitulo().toLowerCase(Locale.ROOT).contains(termoNormalizado))
                .filter(filme -> generoNormalizado.isEmpty()
                        || filme.getGenero().equalsIgnoreCase(generoNormalizado))
                .sorted(Comparator.comparing(Filme::getTitulo, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    @Transactional(readOnly = true)
    public List<String> generos() {
        return repository.findAll().stream()
                .map(Filme::getGenero)
                .distinct()
                .sorted()
                .toList();
    }

    @Transactional(readOnly = true)
    public List<Filme> sugerir(String genero) {
        if (genero == null || genero.isBlank()) {
            return List.of();
        }
        return repository.findAll().stream()
                .filter(filme -> filme.getGenero().equalsIgnoreCase(genero.trim()))
                .limit(4)
                .toList();
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
