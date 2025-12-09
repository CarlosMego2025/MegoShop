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
import java.util.List;
import java.util.Optional;

public interface ProductoRepository extends Repository<Producto, Integer> {
    List<Producto> findByNombreContaining(String keyword);
    List<Producto> findByCategoriaId(Integer categoriaId);
    List<Producto> findByPrecioBetween(Double min, Double max);
    List<Producto> findByStockLessThan(Integer stock);
    Optional<Producto> findByCodigo(String codigo);
}