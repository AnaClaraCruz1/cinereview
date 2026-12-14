package br.com.cinereview.service;

import br.com.cinereview.model.Filme;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;

@Service
public class FilmeService {

    private final Map<Long, Filme> filmes = new LinkedHashMap<>();
    private final AtomicLong sequencia = new AtomicLong();

    public Filme salvar(Filme filme) {
        filme.setId(sequencia.incrementAndGet());
        filmes.put(filme.getId(), filme);
        return filme;
    }

    public List<Filme> listar() {
        return new ArrayList<>(filmes.values());
    }

    public Optional<Filme> buscar(Long id) {
        return Optional.ofNullable(filmes.get(id));
    }

    public List<Filme> buscar(String termo, String genero) {
        String termoNormalizado = termo == null ? "" : termo.trim().toLowerCase(Locale.ROOT);
        String generoNormalizado = genero == null ? "" : genero.trim();

        return filmes.values().stream()
                .filter(filme -> termoNormalizado.isEmpty()
                        || filme.getTitulo().toLowerCase(Locale.ROOT).contains(termoNormalizado))
                .filter(filme -> generoNormalizado.isEmpty()
                        || filme.getGenero().equalsIgnoreCase(generoNormalizado))
                .sorted(Comparator.comparing(Filme::getTitulo, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    public List<String> generos() {
        return filmes.values().stream()
                .map(Filme::getGenero)
                .distinct()
                .sorted()
                .toList();
    }

    public List<Filme> sugerir(String genero) {
        if (genero == null || genero.isBlank()) {
            return List.of();
        }

        return filmes.values().stream()
                .filter(filme -> filme.getGenero().equalsIgnoreCase(genero.trim()))
                .limit(4)
                .toList();
    }
}
