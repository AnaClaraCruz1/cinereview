package br.com.cinereview.service;

import br.com.cinereview.model.Analise;
import br.com.cinereview.model.Filme;
import br.com.cinereview.repository.AnaliseRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AnaliseService {

    private final AnaliseRepository repository;

    public AnaliseService(AnaliseRepository repository) {
        this.repository = repository;
    }

    public Analise salvar(Filme filme, Analise analise) {
        analise.setFilme(filme);
        return repository.save(analise);
    }

    public Analise salvar(Analise analise) {
        return repository.save(analise);
    }

    @Transactional(readOnly = true)
    public List<Analise> listar(Long filmeId) {
        return repository.findByFilme_Id(filmeId);
    }

    @Transactional(readOnly = true)
    public List<Analise> listarTodas() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Analise> buscar(Long id) {
        return repository.findById(id);
    }

    @Transactional(readOnly = true)
    public double media(Long filmeId) {
        return listar(filmeId).stream()
                .mapToDouble(Analise::getNota)
                .average()
                .orElse(0);
    }

    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
