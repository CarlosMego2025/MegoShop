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
import java.util.List;
import java.util.Optional;

public interface ProductoService {
    Producto crearProducto(String nombre, String descripcion, Double precio, 
                          Integer stock, Categoria categoria);
    Producto actualizarProducto(Integer id, Producto producto);
    Optional<Producto> obtenerProducto(Integer id);
    List<Producto> listarProductos();
    List<Producto> buscarProductosPorNombre(String nombre);
    List<Producto> buscarProductosPorCategoria(Integer categoriaId);
    void reducirStock(Integer productoId, Integer cantidad);
    void aumentarStock(Integer productoId, Integer cantidad);
    void eliminarProducto(Integer id);
}