package com.megoshop.test;

import com.megoshop.domain.*;
import com.megoshop.repository.*;
import com.megoshop.service.PedidoService;
import com.megoshop.service.PedidoServiceImpl;
import com.megoshop.strategy.CalculoPrecioRegular;

public class TestIntegracion {
    public static void main(String[] args) {
        System.out.println("=== TEST DE INTEGRACIÓN MEGOSHOP ===\n");
        
        try {
            // 1. Inicializar repositorios
            MemoryCategoriaRepository categoriaRepo = new MemoryCategoriaRepository();
            MemoryProductoRepository productoRepo = new MemoryProductoRepository();
            MemoryClienteRepository clienteRepo = new MemoryClienteRepository();
            MemoryPedidoRepository pedidoRepo = new MemoryPedidoRepository();
            
            // 2. Crear datos de prueba
            System.out.println("1. Creando categorías...");
            Categoria categoria = new Categoria(1, "Electrónicos", "Productos electrónicos");
            categoriaRepo.save(categoria);
            System.out.println("   ✅ Categoría creada: " + categoria.getNombre());
            
            System.out.println("\n2. Creando productos...");
            Producto producto1 = new Producto(1, "Laptop Test", "Laptop de prueba", 1000.00, 10, categoria);
            Producto producto2 = new Producto(2, "Mouse Test", "Mouse de prueba", 50.00, 20, categoria);
            
            productoRepo.save(producto1);
            productoRepo.save(producto2);
            System.out.println("   ✅ Productos creados: " + productoRepo.findAll().size());
            
            System.out.println("\n3. Creando cliente...");
            Cliente cliente = new Cliente(1, "12345678", "Cliente", "Test", 
                "test@email.com", "Dirección test", "999999999");
            clienteRepo.save(cliente);
            System.out.println("   ✅ Cliente creado: " + cliente.getNombres());
            
            // 3. Crear y procesar pedido
            System.out.println("\n4. Creando pedido...");
            PedidoService pedidoService = new PedidoServiceImpl(pedidoRepo, productoRepo);
            
            Pedido pedido = pedidoService.crearPedido(cliente);
            System.out.println("   ✅ Pedido creado");
            
            // Agregar productos al pedido
            DetallePedido detalle1 = new DetallePedido(producto1, 2);
            DetallePedido detalle2 = new DetallePedido(producto2, 3);
            
            pedidoService.agregarProducto(pedido, detalle1);
            pedidoService.agregarProducto(pedido, detalle2);
            System.out.println("   ✅ Productos agregados al pedido: " + pedido.getDetalles().size());
            
            // Procesar pedido
            pedidoService.procesarPedido(pedido, new CalculoPrecioRegular());
            System.out.println("   ✅ Pedido procesado");
            System.out.println("   Total calculado: S/ " + pedido.getTotal());
            
            // Guardar pedido
            Pedido pedidoGuardado = pedidoService.guardarPedido(pedido);
            System.out.println("   ✅ Pedido guardado con código: " + pedidoGuardado.getCodigo());
            
            // 4. Verificar resultados
            System.out.println("\n=== RESULTADOS ===");
            System.out.println("Productos en sistema: " + productoRepo.findAll().size());
            System.out.println("Clientes en sistema: " + clienteRepo.findAll().size());
            System.out.println("Pedidos en sistema: " + pedidoRepo.findAll().size());
            
            // Verificar stock
            Producto p1Actualizado = productoRepo.findById(1).orElseThrow();
            Producto p2Actualizado = productoRepo.findById(2).orElseThrow();
            System.out.println("\nStock actualizado:");
            System.out.println("Laptop Test: " + p1Actualizado.getStock() + " unidades (debería ser 8)");
            System.out.println("Mouse Test: " + p2Actualizado.getStock() + " unidades (debería ser 17)");
            
            // Verificar pedidos guardados
            System.out.println("\nPedidos guardados en ArrayList:");
            pedidoRepo.findAll().forEach(p -> {
                System.out.println("  - " + p.getCodigo() + 
                    " | Cliente: " + p.getCliente().getNombres() +
                    " | Total: S/ " + p.getTotal() +
                    " | Productos: " + p.getDetalles().size());
            });
            
            System.out.println("\n✅ TEST COMPLETADO EXITOSAMENTE!");
            
        } catch (Exception e) {
            System.err.println("❌ Error en test: " + e.getMessage());
            e.printStackTrace();
        }
    }
}