/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.factory;

/**
 *
 * @author CARLOS
 */
 

import com.megoshop.domain.Cliente;
import com.megoshop.domain.Pedido;

public class PedidoFactory {
    
    public static Pedido crearPedidoVacio() {
        return new Pedido();
    }
    
    public static Pedido crearPedidoConCliente(Cliente cliente) {
        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        return pedido;
    }
    
    public static Pedido crearPedidoExpress(Cliente cliente, String tipoDescuento) {
        Pedido pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.setTipoDescuento(tipoDescuento);
        pedido.setEstado("EXPRESS");
        return pedido;
    }
}