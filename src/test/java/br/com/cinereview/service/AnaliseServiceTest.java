package br.com.cinereview.service;
import br.com.cinereview.model.*;import org.junit.jupiter.api.Test;import static org.junit.jupiter.api.Assertions.*;
class AnaliseServiceTest {
 @Test void deveAssociarAnalisesECalcularMedia(){AnaliseService s=new AnaliseService();Filme f=new Filme(1L,"Central","Sinopse","Drama",1998);s.salvar(f,new Analise(null,null,"Ótimo",9.0));s.salvar(f,new Analise(null,null,"Muito bom",7.0));assertEquals(2,s.listar(1L).size());assertEquals(8.0,s.media(1L),0.001);}
}