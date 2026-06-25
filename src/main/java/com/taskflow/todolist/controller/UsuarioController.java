package com.taskflow.todolist.controller;

import com.taskflow.todolist.model.Usuario;
import com.taskflow.todolist.repository.UsuarioRepository;
import com.taskflow.todolist.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import jakarta.servlet.http.HttpServletRequest;
import java.util.Optional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }
    
    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("usuarioForm") Usuario usuario, HttpServletRequest request) {
        service.salvar(usuario);
        return "redirect:/login";
    }
    /*
    @PostMapping("/login")
    public String login (String nome, String senha){
        Optional<Usuario> usuario = UsuarioRepository.acharPeloNome(nome);
    }*/
}