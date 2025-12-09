/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.repository;

/**
 *
 * @author CARLOS
 */
 

import com.megoshop.domain.Producto;
import com.megoshop.repository.ProductoRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

public class MemoryProductoRepository implements ProductoRepository {
    private final List<Producto> productos = new ArrayList<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);
    
    @Override
    public Producto save(Producto producto) {
        if (producto.getId() == null) {
            producto.setId(idGenerator.getAndIncrement());
        } else {
            delete(producto.getId());
        }
        productos.add(producto);
        return producto;
    }
    
    @Override
    public Optional<Producto> findById(Integer id) {
        return productos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }
    
    @Override
    public List<Producto> findAll() {
        return new ArrayList<>(productos);
    }
    
    @Override
    public void delete(Integer id) {
        productos.removeIf(p -> p.getId().equals(id));
    }
    
    @Override
    public Producto update(Producto producto) {
        return save(producto);
    }
    
    @Override
    public List<Producto> findByNombreContaining(String keyword) {
        return productos.stream()
                .filter(p -> p.getNombre().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }
    
    @Override
    public List<Producto> findByCategoriaId(Integer categoriaId) {
        return productos.stream()
                .filter(p -> p.getCategoria() != null && p.getCategoria().getId().equals(categoriaId))
                .toList();
    }
    
    @Override
    public List<Producto> findByPrecioBetween(Double min, Double max) {
        return productos.stream()
                .filter(p -> p.getPrecio() >= min && p.getPrecio() <= max)
                .toList();
    }
    
    @Override
    public List<Producto> findByStockLessThan(Integer stock) {
        return productos.stream()
                .filter(p -> p.getStock() < stock)
                .toList();
    }
    
    @Override
    public Optional<Producto> findByCodigo(String codigo) {
        return productos.stream()
                .filter(p -> generarCodigoProducto(p.getId()).equals(codigo))
                .findFirst();
    }
    
    // Método auxiliar para generar código de producto
    private String generarCodigoProducto(Integer id) {
        return "PROD-" + String.format("%04d", id);
    }
}
