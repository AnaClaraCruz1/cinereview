package br.com.cinereview.controller;
import br.com.cinereview.model.*; import br.com.cinereview.service.*; import jakarta.validation.Valid; import org.springframework.stereotype.Controller; import org.springframework.ui.Model; import org.springframework.validation.BindingResult; import org.springframework.web.bind.annotation.*; import org.springframework.web.servlet.mvc.support.RedirectAttributes;
@Controller
public class FilmeController {
 private final FilmeService filmes; private final AnaliseService analises;
 public FilmeController(FilmeService f,AnaliseService a){filmes=f;analises=a;}
 @GetMapping("/") public String inicio(@RequestParam(required=false) String busca,@RequestParam(required=false) String genero,Model m){
 var lista=filmes.buscar(busca,genero);m.addAttribute("filmes",lista);m.addAttribute("busca",busca);m.addAttribute("genero",genero);m.addAttribute("generos",filmes.generos());m.addAttribute("total",filmes.listar().size());m.addAttribute("sugestoes",filmes.sugerir(genero));return "inicio";}
 @GetMapping("/filmes/novo") public String novo(Model m){m.addAttribute("filme",new Filme());return "filmes/formulario";}
 @PostMapping("/filmes") public String salvar(@Valid @ModelAttribute Filme filme,BindingResult r,RedirectAttributes a){if(r.hasErrors())return "filmes/formulario";filmes.salvar(filme);a.addFlashAttribute("sucesso","Filme cadastrado com sucesso!");return "redirect:/";}
 @GetMapping("/filmes/{id}") public String detalhe(@PathVariable Long id,Model m,RedirectAttributes a){var f=filmes.buscar(id);if(f.isEmpty()){a.addFlashAttribute("erro","Filme não encontrado.");return "redirect:/";}m.addAttribute("filme",f.get());m.addAttribute("analises",analises.listar(id));m.addAttribute("media",analises.media(id));m.addAttribute("novaAnalise",new Analise());return "filmes/detalhes";}
}