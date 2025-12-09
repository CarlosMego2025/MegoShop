/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.service;

/**
 *
 * @author CARLOS
 */
 

import com.megoshop.domain.Producto;
import com.megoshop.domain.Categoria;
import com.megoshop.repository.ProductoRepository;
import com.megoshop.repository.CategoriaRepository;
import com.megoshop.service.ProductoService;
import java.util.List;
import java.util.Optional;

public class ProductoServiceImpl implements ProductoService {
    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    
    public ProductoServiceImpl(ProductoRepository productoRepository, 
                              CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }
    
    @Override
    public Producto crearProducto(String nombre, String descripcion, Double precio, 
                                 Integer stock, Categoria categoria) {
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor a 0");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
        
        Producto producto = new Producto();
        producto.setNombre(nombre);
        producto.setDescripcion(descripcion);
        producto.setPrecio(precio);
        producto.setStock(stock);
        producto.setCategoria(categoria);
        
        return productoRepository.save(producto);
    }
    
    @Override
    public Producto actualizarProducto(Integer id, Producto productoActualizado) {
        return productoRepository.findById(id)
            .map(productoExistente -> {
                productoExistente.setNombre(productoActualizado.getNombre());
                productoExistente.setDescripcion(productoActualizado.getDescripcion());
                productoExistente.setPrecio(productoActualizado.getPrecio());
                productoExistente.setStock(productoActualizado.getStock());
                productoExistente.setCategoria(productoActualizado.getCategoria());
                return productoRepository.update(productoExistente);
            })
            .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado con ID: " + id));
    }
    
    @Override
    public Optional<Producto> obtenerProducto(Integer id) {
        return productoRepository.findById(id);
    }
    
    @Override
    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }
    
    @Override
    public List<Producto> buscarProductosPorNombre(String nombre) {
        return productoRepository.findByNombreContaining(nombre);
    }
    
    @Override
    public List<Producto> buscarProductosPorCategoria(Integer categoriaId) {
        return productoRepository.findByCategoriaId(categoriaId);
    }
    
    @Override
    public void reducirStock(Integer productoId, Integer cantidad) {
        productoRepository.findById(productoId).ifPresent(producto -> {
            if (producto.getStock() < cantidad) {
                throw new IllegalArgumentException("Stock insuficiente. Disponible: " + producto.getStock());
            }
            producto.setStock(producto.getStock() - cantidad);
            productoRepository.update(producto);
        });
    }
    
    @Override
    public void aumentarStock(Integer productoId, Integer cantidad) {
        productoRepository.findById(productoId).ifPresent(producto -> {
            producto.setStock(producto.getStock() + cantidad);
            productoRepository.update(producto);
        });
    }
    
    @Override
    public void eliminarProducto(Integer id) {
        productoRepository.delete(id);
    }
}