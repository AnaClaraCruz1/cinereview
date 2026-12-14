package br.com.cinereview.service;
import br.com.cinereview.model.Filme;import org.junit.jupiter.api.Test;import static org.junit.jupiter.api.Assertions.*;
class FilmeServiceTest {
 @Test void deveCadastrarEConsultarFilme(){FilmeService s=new FilmeService();Filme f=new Filme(null,"Central do Brasil","Sinopse","Drama",1998);s.salvar(f);assertNotNull(f.getId());assertEquals("Central do Brasil",s.buscar(f.getId()).orElseThrow().getTitulo());}
 @Test void deveFiltrarPorTituloEGênero(){FilmeService s=new FilmeService();s.salvar(new Filme(null,"Central do Brasil","S","Drama",1998));s.salvar(new Filme(null,"O Auto da Compadecida","S","Comédia",2000));assertEquals(1,s.buscar("central","").size());assertEquals(1,s.buscar("","Comédia").size());}
}