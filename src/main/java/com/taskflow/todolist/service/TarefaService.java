package com.taskflow.todolist.service;

import com.taskflow.todolist.model.Tarefa;
import com.taskflow.todolist.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TarefaService {

    @Autowired
    private TarefaRepository repository;

    public TarefaService(TarefaRepository repository) {
        this.repository = repository;
    }

    public List<Tarefa> listarTodos() {
        return repository.findAll();
    }

    public Tarefa buscarPorID(Long id){
        return repository.findById(id).orElse(null);
    }

    public void salvar(Tarefa tarefa) {
        repository.save(tarefa);
    }


    public void excluir(Long id) {
        repository.deleteById(id);
    }
}
