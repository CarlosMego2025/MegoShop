/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.service;

/**
 *
 * @author CARLOS
 */
 

import com.megoshop.domain.Pedido;
import com.megoshop.domain.Cliente;
import com.megoshop.domain.DetallePedido;
import com.megoshop.domain.Producto;
import com.megoshop.factory.PedidoFactory;
import com.megoshop.repository.PedidoRepository;
import com.megoshop.repository.ProductoRepository;
import com.megoshop.service.PedidoService;
import com.megoshop.strategy.CalculoPrecioStrategy;

public class PedidoServiceImpl implements PedidoService {
    private final PedidoRepository pedidoRepository;
    private final ProductoRepository productoRepository;
    
    public PedidoServiceImpl(PedidoRepository pedidoRepository, 
                            ProductoRepository productoRepository) {
        this.pedidoRepository = pedidoRepository;
        this.productoRepository = productoRepository;
    }
    
    @Override
    public Pedido crearPedido(Cliente cliente) {
        return PedidoFactory.crearPedidoConCliente(cliente);
    }
    
    @Override
    public void agregarProducto(Pedido pedido, DetallePedido detalle) {
        // Validar stock
        Producto producto = detalle.getProducto();
        if (producto.getStock() >= detalle.getCantidad()) {
            pedido.agregarDetalle(detalle);
            // Actualizar stock (en memoria)
            producto.setStock(producto.getStock() - detalle.getCantidad());
            productoRepository.update(producto);
        } else {
            throw new IllegalArgumentException("Stock insuficiente para " + producto.getNombre());
        }
    }
    
    @Override
    public void removerProducto(Pedido pedido, DetallePedido detalle) {
        pedido.removerDetalle(detalle);
        // Restaurar stock
        Producto producto = detalle.getProducto();
        producto.setStock(producto.getStock() + detalle.getCantidad());
        productoRepository.update(producto);
    }
    
    @Override
    public Pedido procesarPedido(Pedido pedido, CalculoPrecioStrategy estrategia) {
        System.out.println("Aplicando estrategia: " + estrategia.getNombre());
        Double total = estrategia.calcularTotal(pedido);
        System.out.println("Total calculado: S/ " + total);
        pedido.setEstado("PROCESADO");
        return pedido;
    }
    
    @Override
    public Pedido guardarPedido(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }
}