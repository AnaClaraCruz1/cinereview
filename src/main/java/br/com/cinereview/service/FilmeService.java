package br.com.cinereview.service;
import br.com.cinereview.model.Filme;
import java.util.*; import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;
@Service
public class FilmeService {
 private final Map<Long,Filme> filmes=new LinkedHashMap<>(); private final AtomicLong seq=new AtomicLong();
 public Filme salvar(Filme f){f.setId(seq.incrementAndGet());filmes.put(f.getId(),f);return f;}
 public List<Filme> listar(){return new ArrayList<>(filmes.values());}
 public Optional<Filme> buscar(Long id){return Optional.ofNullable(filmes.get(id));}
 public List<Filme> buscar(String termo,String genero){return filmes.values().stream().filter(f->termo==null||termo.isBlank()||f.getTitulo().toLowerCase().contains(termo.trim().toLowerCase())).filter(f->genero==null||genero.isBlank()||f.getGenero().equalsIgnoreCase(genero)).sorted(Comparator.comparing(Filme::getTitulo,String.CASE_INSENSITIVE_ORDER)).toList();}
 public List<String> generos(){return filmes.values().stream().map(Filme::getGenero).distinct().sorted().toList();}
 public List<Filme> sugerir(String genero){if(genero==null||genero.isBlank())return List.of();return filmes.values().stream().filter(f->f.getGenero().equalsIgnoreCase(genero)).limit(4).toList();}
}