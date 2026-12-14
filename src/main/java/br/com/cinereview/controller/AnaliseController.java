package br.com.cinereview.controller;
import br.com.cinereview.model.Analise; import br.com.cinereview.service.*; import jakarta.validation.Valid; import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.validation.BindingResult; import org.springframework.web.bind.annotation.*; import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
public class AnaliseController {
 private final FilmeService filmes;private final AnaliseService analises;
 public AnaliseController(FilmeService f,AnaliseService a){filmes=f;analises=a;}
 @PostMapping("/filmes/{id}/analises") public String salvar(@PathVariable Long id,@Valid @ModelAttribute("novaAnalise") Analise nova,BindingResult r,Model m,RedirectAttributes flash){
 var f=filmes.buscar(id);if(f.isEmpty()){flash.addFlashAttribute("erro","Filme não encontrado.");return "redirect:/";}
 if(r.hasErrors()){m.addAttribute("filme",f.get());m.addAttribute("analises",analises.listar(id));m.addAttribute("media",analises.media(id));m.addAttribute("novaAnalise",nova);return "filmes/detalhes";}
 nova.setId(null);analises.salvar(f.get(),nova);flash.addFlashAttribute("sucesso","Análise registrada!");return "redirect:/filmes/"+id;}
}