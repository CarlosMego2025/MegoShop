/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.repository;

/**
 *
 * @author CARLOS
 */
 

import com.megoshop.domain.Usuario;
import com.megoshop.repository.UsuarioRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

public class MemoryUsuarioRepository implements UsuarioRepository {
    private final List<Usuario> usuarios = new ArrayList<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);
    
    @Override
    public Usuario save(Usuario usuario) {
        if (usuario.getId() == null) {
            usuario.setId(idGenerator.getAndIncrement());
        } else {
            delete(usuario.getId());
        }
        usuarios.add(usuario);
        return usuario;
    }
    
    @Override
    public Optional<Usuario> findById(Integer id) {
        return usuarios.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst();
    }
    
    @Override
    public List<Usuario> findAll() {
        return new ArrayList<>(usuarios);
    }
    
    @Override
    public void delete(Integer id) {
        usuarios.removeIf(u -> u.getId().equals(id));
    }
    
    @Override
    public Usuario update(Usuario usuario) {
        return save(usuario);
    }
    
    @Override
    public Optional<Usuario> findByUsername(String username) {
        return usuarios.stream()
                .filter(u -> u.getUsername().equals(username))
                .findFirst();
    }
    
    @Override
    public Optional<Usuario> findByUsernameAndPassword(String username, String password) {
        return usuarios.stream()
                .filter(u -> u.getUsername().equals(username) && u.getPassword().equals(password))
                .findFirst();
    }
    
    @Override
    public List<Usuario> findByRol(String rol) {
        return usuarios.stream()
                .filter(u -> u.getRol().equals(rol))
                .toList();
    }
}
