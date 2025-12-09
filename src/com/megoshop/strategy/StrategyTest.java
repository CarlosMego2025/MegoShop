/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.strategy;

/**
 *
 * @author CARLOS
 */
 

import com.megoshop.domain.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StrategyTest {
    private Pedido pedido;
    private Producto producto;
    
    @BeforeEach
    void setUp() {
        Cliente cliente = new Cliente(1, "70123456", "Juan", "Pérez", 
            "juan@email.com", "Av. Principal 123", "999888777");
        
        Categoria categoria = new Categoria(1, "Electrónicos", "Productos electrónicos");
        producto = new Producto(1, "Laptop", "Laptop gaming", 1000.00, 10, categoria);
        
        pedido = new Pedido();
        pedido.setCliente(cliente);
        pedido.agregarDetalle(new DetallePedido(producto, 2)); // Subtotal: 2000
    }
    
    @Test
    void testCalculoPrecioRegular() {
        CalculoPrecioStrategy estrategia = new CalculoPrecioRegular();
        Double total = estrategia.calcularTotal(pedido);
        
        // 2000 + 18% IGV = 2360
        assertEquals(2360.00, total, 0.01);
        assertEquals("PRECIO REGULAR", estrategia.getNombre());
    }
    
    @Test
    void testCalculoPrecioConDescuento() {
        CalculoPrecioStrategy estrategia = new CalculoPrecioConDescuento(10.0);
        Double total = estrategia.calcularTotal(pedido);
        
        // 2000 - 10% = 1800 + 18% IGV = 2124
        assertEquals(2124.00, total, 0.01);
        assertEquals("DESCUENTO 10.0%", estrategia.getNombre());
    }
    
    @Test
    void testCalculoPrecioBlackFriday() {
        CalculoPrecioStrategy estrategia = new CalculoPrecioBlackFriday();
        Double total = estrategia.calcularTotal(pedido);
        
        // 2000 - 30% = 1400 + 10% IGV = 1540
        assertEquals(1540.00, total, 0.01);
        assertEquals("BLACK FRIDAY", estrategia.getNombre());
    }
}
