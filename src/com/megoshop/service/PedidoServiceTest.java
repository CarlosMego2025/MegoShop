/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.service;

/**
 *
 * @author CARLOS
 */
 

import com.megoshop.domain.*;
import com.megoshop.repository.MemoryPedidoRepository;
import com.megoshop.repository.MemoryProductoRepository;
import com.megoshop.service.PedidoServiceImpl;
import com.megoshop.strategy.CalculoPrecioRegular;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PedidoServiceTest {
    private PedidoService pedidoService;
    private MemoryPedidoRepository pedidoRepo;
    private MemoryProductoRepository productoRepo;
    private Cliente clienteDemo;
    private Categoria categoriaDemo;
    
    @BeforeEach
    void setUp() {
        pedidoRepo = new MemoryPedidoRepository();
        productoRepo = new MemoryProductoRepository();
        pedidoService = new PedidoServiceImpl(pedidoRepo, productoRepo);
        
        clienteDemo = new Cliente(1, "70123456", "Juan", "Pérez", 
            "juan@email.com", "Av. Principal 123", "999888777");
        
        categoriaDemo = new Categoria(1, "Electrónicos", "Productos electrónicos");
        
        Producto producto = new Producto(1, "Laptop", "Laptop gaming", 5000.00, 10, categoriaDemo);
        productoRepo.save(producto);
    }
    
    @Test
    void testCrearPedido() {
        Pedido pedido = pedidoService.crearPedido(clienteDemo);
        
        assertNotNull(pedido);
        assertEquals(clienteDemo, pedido.getCliente());
        assertEquals("PENDIENTE", pedido.getEstado());
        assertTrue(pedido.getDetalles().isEmpty());
    }
    
    @Test
    void testAgregarProducto() {
        Pedido pedido = pedidoService.crearPedido(clienteDemo);
        Producto producto = productoRepo.findById(1).orElseThrow();
        DetallePedido detalle = new DetallePedido(producto, 2);
        
        pedidoService.agregarProducto(pedido, detalle);
        
        assertEquals(1, pedido.getDetalles().size());
        assertEquals(8, producto.getStock()); // Stock debería reducirse
    }
    
    @Test
    void testProcesarPedido() {
        Pedido pedido = pedidoService.crearPedido(clienteDemo);
        Producto producto = productoRepo.findById(1).orElseThrow();
        DetallePedido detalle = new DetallePedido(producto, 1);
        
        pedidoService.agregarProducto(pedido, detalle);
        pedidoService.procesarPedido(pedido, new CalculoPrecioRegular());
        
        assertEquals("PROCESADO", pedido.getEstado());
        assertNotNull(pedido.getTotal());
        assertTrue(pedido.getTotal() > 0);
    }
    
    @Test
    void testGuardarPedido() {
        Pedido pedido = pedidoService.crearPedido(clienteDemo);
        Producto producto = productoRepo.findById(1).orElseThrow();
        DetallePedido detalle = new DetallePedido(producto, 1);
        
        pedidoService.agregarProducto(pedido, detalle);
        Pedido pedidoGuardado = pedidoService.guardarPedido(pedido);
        
        assertNotNull(pedidoGuardado.getId());
        assertNotNull(pedidoGuardado.getCodigo());
        assertTrue(pedidoGuardado.getCodigo().startsWith("PED-"));
        
        // Verificar que se guardó en el repositorio
        assertTrue(pedidoRepo.findById(pedidoGuardado.getId()).isPresent());
    }
}
