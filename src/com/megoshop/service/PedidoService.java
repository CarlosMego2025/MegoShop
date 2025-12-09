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
import com.megoshop.strategy.CalculoPrecioStrategy;

public interface PedidoService {
    Pedido crearPedido(Cliente cliente);
    void agregarProducto(Pedido pedido, DetallePedido detalle);
    void removerProducto(Pedido pedido, DetallePedido detalle);
    Pedido procesarPedido(Pedido pedido, CalculoPrecioStrategy estrategia);
    Pedido guardarPedido(Pedido pedido);
}