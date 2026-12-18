package br.com.cinereview.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class GerenciamentoController {

    @GetMapping("/gerenciar")
    public String gerenciar() {
        return "gerenciar";
    }
}
