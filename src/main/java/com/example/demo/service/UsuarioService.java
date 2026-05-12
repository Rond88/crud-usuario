package com.example.demo.service;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository oUsuarioRepository;

    public List<Usuario> getAll(){
        return oUsuarioRepository.findAll();
    }

    public Usuario sava(Usuario u){
        return oUsuarioRepository.save(u);
    }

    public void delete(Long id){
        oUsuarioRepository.deleteById(id);
    }
}
