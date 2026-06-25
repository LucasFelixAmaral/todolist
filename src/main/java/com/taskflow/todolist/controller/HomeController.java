package com.taskflow.todolist.controller;

import com.taskflow.todolist.model.Usuario;
import com.taskflow.todolist.service.TarefaService;
import com.taskflow.todolist.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final UsuarioService usuarioService;
    private final TarefaService tarefaService;

    public HomeController(
            UsuarioService usuarioService,
            TarefaService tarefaService) {

        this.usuarioService = usuarioService;
        this.tarefaService = tarefaService;
    }

    @GetMapping("/")
    public String home(Model model){

        model.addAttribute("tarefas", tarefaService.listarTodos());

        return "home";
    }

    @GetMapping("/login")
    public String login(){
        return "login";
    }

    @GetMapping("/cadastro")
    public String cadastro(Model model){
        model.addAttribute("usuarioForm", new Usuario());
        return "cadastro";
    }
}