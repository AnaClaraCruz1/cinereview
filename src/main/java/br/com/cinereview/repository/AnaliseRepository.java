package br.com.cinereview.repository;

import br.com.cinereview.model.Analise;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnaliseRepository extends JpaRepository<Analise, Long> {
    List<Analise> findByFilme_Id(Long filmeId);
}
