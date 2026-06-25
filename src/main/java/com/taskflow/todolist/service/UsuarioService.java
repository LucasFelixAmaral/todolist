package com.taskflow.todolist.service;

import com.taskflow.todolist.model.Usuario;
import com.taskflow.todolist.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public List<Usuario> listarTodos(){
        return repository.findAll();
    }

    public Usuario buscarPorId(Long id){
        return repository.findById(id).orElse(null);
    }

    public void salvar(Usuario usuario){
        repository.save(usuario);
    }

    public void excluir(Long id){
        repository.deleteById(id);
    }
}
