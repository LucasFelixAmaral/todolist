package com.taskflow.todolist.controller;

import com.taskflow.todolist.model.Tarefa;
import com.taskflow.todolist.service.TarefaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired
    private TarefaService service;

    @PostMapping
    public String salvar(Tarefa tarefa){

        service.salvar(tarefa);

        return "redirect:/";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id){

        service.excluir(id);

        return "redirect:/";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model){

        model.addAttribute("tarefas", service.listarTodos());
        model.addAttribute("tarefaEditando", service.buscarPorID(id));

        return "home";
    }

    @PostMapping("/atualizar")
    public String atualizar(Tarefa tarefa){

        service.salvar(tarefa);

        return "redirect:/";
    }
}