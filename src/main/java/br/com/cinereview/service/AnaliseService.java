package br.com.cinereview.service;
import br.com.cinereview.model.*; import java.util.*; import java.util.concurrent.atomic.AtomicLong; import org.springframework.stereotype.Service;
@Service
public class AnaliseService {
 private final Map<Long,List<Analise>> dados=new LinkedHashMap<>(); private final AtomicLong seq=new AtomicLong();
 public Analise salvar(Filme f,Analise a){a.setId(seq.incrementAndGet());a.setFilme(f);dados.computeIfAbsent(f.getId(),k->new ArrayList<>()).add(a);return a;}
 public List<Analise> listar(Long id){return List.copyOf(dados.getOrDefault(id,List.of()));}
 public double media(Long id){return listar(id).stream().mapToDouble(Analise::getNota).average().orElse(0);}
}