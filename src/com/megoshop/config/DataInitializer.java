package com.megoshop.config;

import com.megoshop.domain.*;
import com.megoshop.repository.*;
import java.time.LocalDateTime;

public class DataInitializer {
    
    public static void initializeDemoData() {
        System.out.println("=== INICIALIZANDO DATOS DEMO ===");
        
        try {
            // Repositorios
            MemoryCategoriaRepository categoriaRepo = new MemoryCategoriaRepository();
            MemoryProductoRepository productoRepo = new MemoryProductoRepository();
            MemoryClienteRepository clienteRepo = new MemoryClienteRepository();
            MemoryUsuarioRepository usuarioRepo = new MemoryUsuarioRepository();
            MemoryPedidoRepository pedidoRepo = new MemoryPedidoRepository();
            
            // 1. Cargar usuarios si no existen
            if (usuarioRepo.findAll().isEmpty()) {
                usuarioRepo.save(new Usuario(1, "admin", "admin123", "ADMIN"));
                usuarioRepo.save(new Usuario(2, "vendedor", "vendedor123", "VENDEDOR"));
                System.out.println("✅ Usuarios demo cargados");
            }
            
            // 2. Cargar categorías si no existen
            if (categoriaRepo.findAll().isEmpty()) {
                categoriaRepo.save(new Categoria(1, "Laptops", "Computadoras portátiles"));
                categoriaRepo.save(new Categoria(2, "Smartphones", "Teléfonos inteligentes"));
                categoriaRepo.save(new Categoria(3, "Accesorios", "Accesorios para computadora"));
                categoriaRepo.save(new Categoria(4, "Tablets", "Dispositivos tablet"));
                categoriaRepo.save(new Categoria(5, "Impresoras", "Impresoras y multifuncionales"));
                System.out.println("✅ Categorías demo cargadas: " + categoriaRepo.findAll().size());
            }
            
            // 3. Cargar clientes si no existen
            if (clienteRepo.findAll().isEmpty()) {
                clienteRepo.save(new Cliente(1, "70123456", "Juan", "Pérez", 
                    "juan.perez@email.com", "Av. Principal 123, Lima", "999888777"));
                clienteRepo.save(new Cliente(2, "70876543", "María", "Gómez", 
                    "maria.gomez@email.com", "Jr. Libertad 456, Lima", "988777666"));
                clienteRepo.save(new Cliente(3, "71234567", "Carlos", "Rodríguez", 
                    "carlos.rod@email.com", "Calle Los Pinos 789, Arequipa", "977666555"));
                System.out.println("✅ Clientes demo cargados: " + clienteRepo.findAll().size());
            }
            
            // 4. Cargar productos si no existen
            if (productoRepo.findAll().isEmpty() && !categoriaRepo.findAll().isEmpty()) {
                Categoria cat1 = categoriaRepo.findById(1).orElse(null);
                Categoria cat2 = categoriaRepo.findById(2).orElse(null);
                Categoria cat3 = categoriaRepo.findById(3).orElse(null);
                
                if (cat1 != null) {
                    productoRepo.save(new Producto(1, "Laptop Dell XPS 13", 
                        "Laptop ultrabook con pantalla InfinityEdge, Intel Core i7", 4500.00, 15, cat1));
                    productoRepo.save(new Producto(2, "Laptop HP Pavilion", 
                        "Laptop para estudiantes, Ryzen 5, 8GB RAM", 3200.00, 20, cat1));
                }
                
                if (cat2 != null) {
                    productoRepo.save(new Producto(3, "iPhone 15 Pro", 
                        "Smartphone Apple con cámara triple, 256GB", 5500.00, 25, cat2));
                    productoRepo.save(new Producto(4, "Samsung Galaxy S24", 
                        "Smartphone Android con pantalla AMOLED", 3800.00, 18, cat2));
                }
                
                if (cat3 != null) {
                    productoRepo.save(new Producto(5, "Mouse Logitech MX Master 3", 
                        "Mouse inalámbrico ergonómico", 250.00, 50, cat3));
                    productoRepo.save(new Producto(6, "Teclado Mecánico RGB", 
                        "Teclado gaming con switches azules", 180.00, 30, cat3));
                }
                
                System.out.println("✅ Productos demo cargados: " + productoRepo.findAll().size());
            }
            
            // 5. Cargar pedidos demo si no existen
            if (pedidoRepo.findAll().isEmpty() && !clienteRepo.findAll().isEmpty() && !productoRepo.findAll().isEmpty()) {
                Cliente cliente1 = clienteRepo.findById(1).orElse(null);
                Cliente cliente2 = clienteRepo.findById(2).orElse(null);
                Producto producto1 = productoRepo.findById(1).orElse(null);
                Producto producto2 = productoRepo.findById(3).orElse(null);
                Producto producto3 = productoRepo.findById(5).orElse(null);
                
                if (cliente1 != null && producto1 != null && producto2 != null) {
                    // Pedido 1 (hoy)
                    Pedido pedido1 = new Pedido();
                    pedido1.setCliente(cliente1);
                    pedido1.setEstado("PROCESADO");
                    pedido1.agregarDetalle(new DetallePedido(producto1, 1));
                    pedido1.agregarDetalle(new DetallePedido(producto2, 1));
                    pedido1.calcularTotales();
                    pedido1.setFecha(LocalDateTime.now());
                    pedidoRepo.save(pedido1);
                    
                    // Pedido 2 (hoy)
                    if (cliente2 != null && producto3 != null) {
                        Pedido pedido2 = new Pedido();
                        pedido2.setCliente(cliente2);
                        pedido2.setEstado("ENTREGADO");
                        pedido2.agregarDetalle(new DetallePedido(producto3, 2));
                        pedido2.calcularTotales();
                        pedido2.setFecha(LocalDateTime.now().minusHours(3));
                        pedidoRepo.save(pedido2);
                    }
                    
                    // Pedido 3 (ayer)
                    Pedido pedido3 = new Pedido();
                    pedido3.setCliente(cliente1);
                    pedido3.setEstado("ENTREGADO");
                    pedido3.agregarDetalle(new DetallePedido(producto2, 1));
                    pedido3.calcularTotales();
                    pedido3.setFecha(LocalDateTime.now().minusDays(1));
                    pedidoRepo.save(pedido3);
                    
                    System.out.println("✅ Pedidos demo cargados: " + pedidoRepo.findAll().size());
                }
            }
            
            System.out.println("=== DATOS DEMO INICIALIZADOS CORRECTAMENTE ===");
            System.out.println("Usuarios: " + usuarioRepo.findAll().size());
            System.out.println("Categorías: " + categoriaRepo.findAll().size());
            System.out.println("Clientes: " + clienteRepo.findAll().size());
            System.out.println("Productos: " + productoRepo.findAll().size());
            System.out.println("Pedidos: " + pedidoRepo.findAll().size());
            
        } catch (Exception e) {
            System.err.println("❌ Error inicializando datos demo: " + e.getMessage());
            e.printStackTrace();
        }
    }
}