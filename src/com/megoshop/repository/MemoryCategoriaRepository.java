/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.repository;

/**
 *
 * @author CARLOS
 */
 

import com.megoshop.domain.Categoria;
import com.megoshop.repository.CategoriaRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

public class MemoryCategoriaRepository implements CategoriaRepository {
    private final List<Categoria> categorias = new ArrayList<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);
    
    @Override
    public Categoria save(Categoria categoria) {
        if (categoria.getId() == null) {
            categoria.setId(idGenerator.getAndIncrement());
        } else {
            delete(categoria.getId());
        }
        categorias.add(categoria);
        return categoria;
    }
    
    @Override
    public Optional<Categoria> findById(Integer id) {
        return categorias.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }
    
    @Override
    public List<Categoria> findAll() {
        return new ArrayList<>(categorias);
    }
    
    @Override
    public void delete(Integer id) {
        categorias.removeIf(c -> c.getId().equals(id));
    }
    
    @Override
    public Categoria update(Categoria categoria) {
        return save(categoria);
    }
    
    @Override
    public Optional<Categoria> findByNombre(String nombre) {
        return categorias.stream()
                .filter(c -> c.getNombre().equalsIgnoreCase(nombre))
                .findFirst();
    }
    
    @Override
    public List<Categoria> findByNombreContaining(String keyword) {
        return categorias.stream()
                .filter(c -> c.getNombre().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }
}