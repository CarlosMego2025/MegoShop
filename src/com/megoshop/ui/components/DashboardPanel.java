package com.megoshop.ui.components;

import com.megoshop.domain.Cliente;
import com.megoshop.repository.PedidoRepository;
import com.megoshop.repository.ProductoRepository;
import com.megoshop.repository.ClienteRepository;
import com.megoshop.repository.*;
import com.megoshop.domain.Pedido;
import com.megoshop.domain.Producto;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class DashboardPanel extends JPanel {
    private final PedidoRepository pedidoRepo;
    private final ProductoRepository productoRepo;
    private final ClienteRepository clienteRepo;
    private Timer timerActualizacion;
    
    public DashboardPanel() {
        this.pedidoRepo = new MemoryPedidoRepository();
        this.productoRepo = new MemoryProductoRepository();
        this.clienteRepo = new MemoryClienteRepository();
        initComponents();
        cargarDatosDemo(); // Cargar datos de ejemplo
        actualizarEstadisticas();
        
        // Timer para actualizar automáticamente cada 30 segundos
        timerActualizacion = new Timer(30000, e -> actualizarEstadisticas());
        timerActualizacion.start();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Panel de estadísticas
        JPanel statsPanel = new JPanel(new GridLayout(2, 2, 20, 20));
        statsPanel.setBorder(BorderFactory.createTitledBorder("📊 Estadísticas en Tiempo Real"));
        
        // Crear tarjetas con IDs para poder actualizarlas
        JPanel cardProductos = crearTarjetaEstadistica("productos", "Productos", 
            "5", "Total de productos registrados", new Color(70, 130, 180));
        
        JPanel cardClientes = crearTarjetaEstadistica("clientes", "Clientes", 
            "8", "Total de clientes registrados", new Color(60, 179, 113));
        
        JPanel cardPedidosHoy = crearTarjetaEstadistica("pedidos", "Pedidos Hoy", 
            "4", "Pedidos realizados hoy", new Color(255, 140, 0));
        
        JPanel cardVentasHoy = crearTarjetaEstadistica("ventas", "Ventas Hoy", 
            "S/ 3000", "Total vendido hoy", new Color(186, 85, 211));
        
        statsPanel.add(cardProductos);
        statsPanel.add(cardClientes);
        statsPanel.add(cardPedidosHoy);
        statsPanel.add(cardVentasHoy);
        
        // Panel de últimas ventas
        JPanel ventasPanel = new JPanel(new BorderLayout());
        ventasPanel.setBorder(BorderFactory.createTitledBorder("🛒 Últimos Pedidos"));
        ventasPanel.setPreferredSize(new Dimension(0, 200));
        
        String[] columnNames = {"Código", "Cliente", "Productos", "Total", "Fecha"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable tableVentas = new JTable(model);
        tableVentas.setRowHeight(25);
        JScrollPane scrollVentas = new JScrollPane(tableVentas);
        
        // Guardar referencia para actualizar
        ventasPanel.putClientProperty("tableModel", model);
        ventasPanel.putClientProperty("table", tableVentas);
        
        ventasPanel.add(scrollVentas, BorderLayout.CENTER);
        
        // Panel de acciones rápidas
        JPanel quickActionsPanel = new JPanel(new GridLayout(1, 4, 10, 10));
        quickActionsPanel.setBorder(BorderFactory.createTitledBorder("⚡ Acciones Rápidas"));
        
        JButton btnNuevoPedido = crearBotonAccion("Nuevo Pedido", "🛒", 
            e -> abrirNuevaVentana("CrearPedidoFrame"));
        JButton btnProductos = crearBotonAccion("Productos", "📦", 
            e -> abrirNuevaVentana("ProductosFrame"));
        JButton btnClientes = crearBotonAccion("Clientes", "👥", 
            e -> abrirNuevaVentana("ClientesFrame"));
        JButton btnReportes = crearBotonAccion("Reportes", "📊", 
            e -> abrirNuevaVentana("ReportesFrame"));
        
        quickActionsPanel.add(btnNuevoPedido);
        quickActionsPanel.add(btnProductos);
        quickActionsPanel.add(btnClientes);
        quickActionsPanel.add(btnReportes);
        
        // Organizar componentes
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(statsPanel, BorderLayout.CENTER);
        centerPanel.add(ventasPanel, BorderLayout.SOUTH);
        
        add(centerPanel, BorderLayout.CENTER);
        add(quickActionsPanel, BorderLayout.SOUTH);
    }
    
    private JPanel crearTarjetaEstadistica(String id, String titulo, String valor, 
                                          String descripcion, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createLineBorder(color, 2));
        card.setBackground(new Color(240, 240, 240));
        card.setName("card-" + id); // Para identificarla luego
        
        JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setForeground(color);
        lblTitulo.setName("titulo-" + id);
        
        JLabel lblValor = new JLabel(valor, SwingConstants.CENTER);
        lblValor.setFont(new Font("Arial", Font.BOLD, 24));
        lblValor.setName("valor-" + id); // Para actualizarlo
        
        JLabel lblDesc = new JLabel(descripcion, SwingConstants.CENTER);
        lblDesc.setFont(new Font("Arial", Font.ITALIC, 10));
        lblDesc.setForeground(Color.GRAY);
        lblDesc.setName("desc-" + id);
        
        card.add(lblTitulo, BorderLayout.NORTH);
        card.add(lblValor, BorderLayout.CENTER);
        card.add(lblDesc, BorderLayout.SOUTH);
        
        return card;
    }
    
private void actualizarEstadisticas() {
    SwingUtilities.invokeLater(() -> {
        try {
            System.out.println("=== ACTUALIZANDO DASHBOARD ===");
            
            // 1. Obtener todos los productos
            List<Producto> productos = productoRepo.findAll();
            System.out.println("Productos encontrados: " + productos.size());
            
            // 2. Obtener todos los clientes
            List<Cliente> clientes = clienteRepo.findAll();
            System.out.println("Clientes encontrados: " + clientes.size());
            
            // 3. Obtener todos los pedidos
            List<Pedido> todosPedidos = pedidoRepo.findAll();
            System.out.println("Total pedidos: " + todosPedidos.size());
            
            // 4. Filtrar pedidos de hoy
            LocalDate hoy = LocalDate.now();
            System.out.println("Fecha hoy: " + hoy);
            
            List<Pedido> pedidosHoy = todosPedidos.stream()
                .filter(p -> {
                    if (p.getFecha() == null) {
                        System.out.println("⚠️ Pedido sin fecha: " + p.getCodigo());
                        return false;
                    }
                    LocalDate fechaPedido = p.getFecha().toLocalDate();
                    boolean esHoy = fechaPedido.equals(hoy);
                    if (esHoy) {
                        System.out.println("✅ Pedido de hoy: " + p.getCodigo() + " - " + fechaPedido);
                    }
                    return esHoy;
                })
                .toList();
            
            System.out.println("Pedidos hoy: " + pedidosHoy.size());
            
            // 5. Calcular ventas de hoy
            double ventasHoy = pedidosHoy.stream()
                .mapToDouble(p -> {
                    Double total = p.getTotal();
                    if (total == null) {
                        System.out.println("⚠️ Pedido sin total: " + p.getCodigo());
                        return 0.0;
                    }
                    return total;
                })
                .sum();
            
            System.out.println("Ventas hoy: S/ " + ventasHoy);
            
            // 6. Actualizar UI
            actualizarTarjeta("productos", String.valueOf(productos.size()));
            actualizarTarjeta("clientes", String.valueOf(clientes.size()));
            actualizarTarjeta("pedidos", String.valueOf(pedidosHoy.size()));
            actualizarTarjeta("ventas", String.format("S/ %.2f", ventasHoy));
            
            // 7. Actualizar tabla de últimos pedidos
            actualizarUltimosPedidos();
            
            System.out.println("=== DASHBOARD ACTUALIZADO ===");
            
        } catch (Exception e) {
            System.err.println("❌ Error actualizando dashboard: " + e.getMessage());
            e.printStackTrace();
        }
    });
}

// Agrega este método para debugging:
private void imprimirPedidosParaDebug() {
    List<Pedido> pedidos = pedidoRepo.findAll();
    System.out.println("\n=== DEBUG PEDIDOS ===");
    for (Pedido pedido : pedidos) {
        System.out.println("Código: " + pedido.getCodigo());
        System.out.println("Fecha: " + pedido.getFecha());
        System.out.println("Total: " + pedido.getTotal());
        System.out.println("Cliente: " + (pedido.getCliente() != null ? pedido.getCliente().getNombres() : "N/A"));
        System.out.println("---");
    }
    System.out.println("Total pedidos: " + pedidos.size());
}
    
    private void actualizarTarjeta(String id, String nuevoValor) {
        Component[] cards = getComponents();
        for (Component card : cards) {
            if (card instanceof JPanel) {
                Component[] componentes = ((JPanel) card).getComponents();
                for (Component comp : componentes) {
                    if (comp instanceof JLabel && comp.getName() != null 
                        && comp.getName().equals("valor-" + id)) {
                        ((JLabel) comp).setText(nuevoValor);
                        return;
                    }
                }
            }
        }
    }
    
    private void actualizarUltimosPedidos() {
        // Buscar el panel de ventas
        Component[] components = getComponents();
        for (Component comp : components) {
            if (comp instanceof JPanel) {
                Object tableModel = ((JPanel) comp).getClientProperty("tableModel");
                Object table = ((JPanel) comp).getClientProperty("table");
                
                if (tableModel instanceof DefaultTableModel && table instanceof JTable) {
                    DefaultTableModel model = (DefaultTableModel) tableModel;
                    JTable tabla = (JTable) table;
                    
                    // Limpiar tabla
                    model.setRowCount(0);
                    
                    // Obtener últimos 5 pedidos (más recientes primero)
                    List<Pedido> todosPedidos = pedidoRepo.findAll();
                    List<Pedido> ultimosPedidos = todosPedidos.stream()
                        .sorted((p1, p2) -> p2.getFecha().compareTo(p1.getFecha()))
                        .limit(5)
                        .toList();
                    
                    // Agregar a la tabla
                    for (Pedido pedido : ultimosPedidos) {
                        String clienteNombre = pedido.getCliente() != null ? 
                            pedido.getCliente().getNombres() : "Cliente Genérico";
                        int numProductos = pedido.getDetalles().size();
                        String fechaFormateada = pedido.getFecha().toLocalDate().toString();
                        
                        Object[] row = {
                            pedido.getCodigo(),
                            clienteNombre,
                            numProductos + " items",
                            String.format("S/ %.2f", pedido.getTotal()),
                            fechaFormateada
                        };
                        model.addRow(row);
                    }
                    
                    tabla.revalidate();
                    tabla.repaint();
                    break;
                }
            }
        }
    }
    
    private void cargarDatosDemo() {
        // Solo cargar datos demo si no hay datos existentes
        if (productoRepo.findAll().isEmpty()) {
            cargarProductosDemo();
        }
        if (clienteRepo.findAll().isEmpty()) {
            cargarClientesDemo();
        }
        if (pedidoRepo.findAll().isEmpty()) {
            cargarPedidosDemo();
        }
    }
    
    private void cargarProductosDemo() {
        System.out.println("Cargando productos demo...");
        
        // Crear categorías demo
        com.megoshop.repository.CategoriaRepository catRepo = new MemoryCategoriaRepository();
        var categoria1 = new com.megoshop.domain.Categoria(1, "Laptops", "Computadoras portátiles");
        var categoria2 = new com.megoshop.domain.Categoria(2, "Smartphones", "Teléfonos inteligentes");
        var categoria3 = new com.megoshop.domain.Categoria(3, "Accesorios", "Accesorios para computadora");
        
        catRepo.save(categoria1);
        catRepo.save(categoria2);
        catRepo.save(categoria3);
        
        // Crear productos demo
        productoRepo.save(new com.megoshop.domain.Producto(1, "Laptop Dell XPS 13", 
            "Laptop ultrabook con pantalla InfinityEdge, Intel Core i7, 16GB RAM, 512GB SSD", 
            4500.00, 15, categoria1));
        
        productoRepo.save(new com.megoshop.domain.Producto(2, "iPhone 15 Pro", 
            "Smartphone Apple con cámara triple, 256GB, color Negro", 
            5500.00, 25, categoria2));
        
        productoRepo.save(new com.megoshop.domain.Producto(3, "Samsung Galaxy S24", 
            "Smartphone Android con pantalla AMOLED, 128GB", 
            3800.00, 18, categoria2));
        
        productoRepo.save(new com.megoshop.domain.Producto(4, "Mouse Logitech MX Master 3", 
            "Mouse inalámbrico ergonómico para productividad", 
            250.00, 50, categoria3));
        
        productoRepo.save(new com.megoshop.domain.Producto(5, "Teclado Mecánico RGB", 
            "Teclado gaming con switches azules y retroiluminación RGB", 
            180.00, 30, categoria3));
        
        productoRepo.save(new com.megoshop.domain.Producto(6, "Monitor LG 27\" 4K", 
            "Monitor UHD 4K con HDR10 y FreeSync", 
            1200.00, 12, categoria3));
        
        productoRepo.save(new com.megoshop.domain.Producto(7, "Tablet Samsung Galaxy Tab S9", 
            "Tablet Android con S-Pen incluido, 256GB", 
            2800.00, 8, categoria2));
        
        productoRepo.save(new com.megoshop.domain.Producto(8, "Laptop HP Pavilion 15", 
            "Laptop para estudiantes, Ryzen 5, 8GB RAM, 256GB SSD", 
            3200.00, 20, categoria1));
    }
    
    private void cargarClientesDemo() {
        System.out.println("Cargando clientes demo...");
        
        clienteRepo.save(new com.megoshop.domain.Cliente(1, "70123456", "Juan", "Pérez", 
            "juan.perez@email.com", "Av. Principal 123, Lima", "999888777"));
        
        clienteRepo.save(new com.megoshop.domain.Cliente(2, "70876543", "María", "Gómez", 
            "maria.gomez@email.com", "Jr. Libertad 456, Lima", "988777666"));
        
        clienteRepo.save(new com.megoshop.domain.Cliente(3, "71234567", "Carlos", "Rodríguez", 
            "carlos.rod@email.com", "Calle Los Pinos 789, Arequipa", "977666555"));
        
        clienteRepo.save(new com.megoshop.domain.Cliente(4, "72345678", "Ana", "Martínez", 
            "ana.martinez@email.com", "Av. Industrial 321, Trujillo", "966555444"));
        
        clienteRepo.save(new com.megoshop.domain.Cliente(5, "73456789", "Luis", "Fernández", 
            "luis.fernandez@email.com", "Calle Las Flores 654, Chiclayo", "955444333"));
    }
    
    private void cargarPedidosDemo() {
        System.out.println("Cargando pedidos demo...");
        
        // Obtener clientes y productos demo
        var cliente1 = clienteRepo.findById(1).orElse(null);
        var cliente2 = clienteRepo.findById(2).orElse(null);
        var producto1 = productoRepo.findById(1).orElse(null);
        var producto2 = productoRepo.findById(2).orElse(null);
        var producto3 = productoRepo.findById(3).orElse(null);
        
        if (cliente1 != null && producto1 != null && producto2 != null) {
            // Pedido 1 (hoy)
            Pedido pedido1 = new Pedido();
            pedido1.setCliente(cliente1);
            pedido1.setEstado("PROCESADO");
            
            // Agregar productos al pedido 1
            pedido1.agregarDetalle(new com.megoshop.domain.DetallePedido(producto1, 1));
            pedido1.agregarDetalle(new com.megoshop.domain.DetallePedido(producto2, 2));
            pedido1.calcularTotales();
            pedido1.setFecha(java.time.LocalDateTime.now());
            
            pedidoRepo.save(pedido1);
            
            // Pedido 2 (hoy)
            if (cliente2 != null && producto3 != null) {
                Pedido pedido2 = new Pedido();
                pedido2.setCliente(cliente2);
                pedido2.setEstado("ENTREGADO");
                
                pedido2.agregarDetalle(new com.megoshop.domain.DetallePedido(producto3, 1));
                pedido2.calcularTotales();
                pedido2.setFecha(java.time.LocalDateTime.now().minusHours(2));
                
                pedidoRepo.save(pedido2);
            }
            
            // Pedido 3 (ayer)
            Pedido pedido3 = new Pedido();
            pedido3.setCliente(cliente1);
            pedido3.setEstado("ENTREGADO");
            
            pedido3.agregarDetalle(new com.megoshop.domain.DetallePedido(producto2, 1));
            pedido3.calcularTotales();
            pedido3.setFecha(java.time.LocalDateTime.now().minusDays(1));
            
            pedidoRepo.save(pedido3);
        }
    }
    
    private JButton crearBotonAccion(String texto, String icono, java.awt.event.ActionListener action) {
        JButton boton = new JButton("<html><center>" + icono + "<br>" + texto + "</center></html>");
        boton.setFont(new Font("Arial", Font.PLAIN, 14));
        boton.setBackground(new Color(240, 248, 255));
        boton.setBorder(BorderFactory.createRaisedBevelBorder());
        boton.addActionListener(action);
        return boton;
    }
    
    private void abrirNuevaVentana(String nombreFrame) {
        try {
            Class<?> frameClass = Class.forName("com.megoshop.ui.frames." + nombreFrame);
            JFrame frame = (JFrame) frameClass.getDeclaredConstructor().newInstance();
            frame.setVisible(true);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al abrir ventana: " + e.getMessage(), 
                                        "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    @Override
    protected void finalize() throws Throwable {
        if (timerActualizacion != null) {
            timerActualizacion.stop();
        }
        super.finalize();
    }
}