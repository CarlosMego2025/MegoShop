/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.ui.frames;

/**
 *
 * @author CARLOS
 */
 

import com.megoshop.adapter.PedidoToPDFAdapter;
import com.megoshop.domain.*;
import com.megoshop.observer.CarritoObserver;
import com.megoshop.observer.CarritoSubject;
import com.megoshop.repository.*;
 import com.megoshop.service.PedidoService;
import com.megoshop.service.PedidoServiceImpl;
 import com.megoshop.strategy.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDateTime;
import java.util.List;

public class CrearPedidoFrame extends JFrame implements CarritoObserver {
    // Repositorios
    private final ClienteRepository clienteRepo;
    private final ProductoRepository productoRepo;
    private final PedidoRepository pedidoRepo;
    
    // Servicios y patrones
    private final PedidoService pedidoService;
    private final CarritoSubject carritoSubject;
    private final List<CalculoPrecioStrategy> estrategiasPrecio;
    
    // UI Components
    private JComboBox<Cliente> cmbClientes;
    private JComboBox<Producto> cmbProductos;
    private JSpinner spnCantidad;
    private JTable tableCarrito;
    private DefaultTableModel tableModel;
    private JLabel lblTotal;
    private JComboBox<String> cmbEstrategias;
    private JTextArea txtDetalles;
    
    // Estado
    private Pedido pedidoActual;
    
    public CrearPedidoFrame() {
        // Inicializar repositorios
        this.clienteRepo = new MemoryClienteRepository();
        this.productoRepo = new MemoryProductoRepository();
        this.pedidoRepo = new MemoryPedidoRepository();
        
        // Inicializar servicios
        this.pedidoService = new PedidoServiceImpl(pedidoRepo, productoRepo);
        
        // Inicializar patrones
        this.carritoSubject = new CarritoSubject();
        this.carritoSubject.agregarObserver(this);
        
        this.estrategiasPrecio = List.of(
            new CalculoPrecioRegular(),
            new CalculoPrecioConDescuento(10.0),
            new CalculoPrecioConDescuento(20.0),
            new CalculoPrecioBlackFriday()
        );
        
        initComponents();
        cargarDatosDemo();
        actualizarCombos();
        crearNuevoPedido();
    }
    
    private void initComponents() {
        setTitle("Crear Nuevo Pedido - MegoShop");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        
        // Panel principal con BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // ===== PANEL SUPERIOR: Selección de cliente =====
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.add(new JLabel("Cliente:"));
        cmbClientes = new JComboBox<>();
        cmbClientes.setPreferredSize(new Dimension(300, 25));
        topPanel.add(cmbClientes);
        
        JButton btnNuevoCliente = new JButton("Nuevo Cliente");
        btnNuevoCliente.addActionListener(e -> {
            new ClientesFrame().setVisible(true);
            actualizarCombos();
        });
        topPanel.add(btnNuevoCliente);
        
        // ===== PANEL CENTRAL IZQUIERDA: Agregar productos =====
        JPanel centerLeftPanel = new JPanel(new BorderLayout(5, 5));
        centerLeftPanel.setBorder(BorderFactory.createTitledBorder("Agregar Productos"));
        
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.add(new JLabel("Producto:"));
        cmbProductos = new JComboBox<>();
        cmbProductos.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, 
                    int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Producto producto) {
                    setText(producto.getNombre() + " - S/ " + producto.getPrecio() + 
                            " (Stock: " + producto.getStock() + ")");
                }
                return this;
            }
        });
        formPanel.add(cmbProductos);
        
        formPanel.add(new JLabel("Cantidad:"));
        spnCantidad = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        formPanel.add(spnCantidad);
        
        JButton btnAgregar = new JButton("Agregar al Carrito");
        btnAgregar.addActionListener(e -> agregarAlCarrito());
        formPanel.add(btnAgregar);
        
        centerLeftPanel.add(formPanel, BorderLayout.NORTH);
        
        // ===== PANEL CENTRAL DERECHA: Carrito =====
        JPanel centerRightPanel = new JPanel(new BorderLayout(5, 5));
        centerRightPanel.setBorder(BorderFactory.createTitledBorder("Carrito de Compras"));
        
        // Tabla del carrito
        String[] columnNames = {"Producto", "Precio Unit.", "Cantidad", "Subtotal"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableCarrito = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tableCarrito);
        centerRightPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Panel inferior del carrito
        JPanel carritoBottomPanel = new JPanel(new BorderLayout());
        lblTotal = new JLabel("Total: S/ 0.00", SwingConstants.RIGHT);
        lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
        carritoBottomPanel.add(lblTotal, BorderLayout.CENTER);
        
        JButton btnRemover = new JButton("Remover Seleccionado");
        btnRemover.addActionListener(e -> removerDelCarrito());
        carritoBottomPanel.add(btnRemover, BorderLayout.EAST);
        
        centerRightPanel.add(carritoBottomPanel, BorderLayout.SOUTH);
        
        // ===== PANEL CENTRAL: Combinar izquierda y derecha =====
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        centerPanel.add(centerLeftPanel);
        centerPanel.add(centerRightPanel);
        
        // ===== PANEL INFERIOR: Estrategias y botones =====
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        
        // Estrategias de precio
        JPanel estrategiasPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        estrategiasPanel.add(new JLabel("Estrategia de Precio:"));
        cmbEstrategias = new JComboBox<>();
        for (CalculoPrecioStrategy estrategia : estrategiasPrecio) {
            cmbEstrategias.addItem(estrategia.getNombre());
        }
        estrategiasPanel.add(cmbEstrategias);
        
        // Área de detalles
        txtDetalles = new JTextArea(3, 40);
        txtDetalles.setBorder(BorderFactory.createTitledBorder("Detalles del Pedido"));
        JScrollPane detallesScroll = new JScrollPane(txtDetalles);
        
        // Botones de acción
        JPanel buttonPanel = new JPanel(new GridLayout(1, 4, 10, 10));
        JButton btnProcesar = new JButton("Procesar Pedido");
        JButton btnGuardar = new JButton("Guardar Pedido");
        JButton btnExportarPDF = new JButton("Exportar a PDF");
        JButton btnCancelar = new JButton("Cancelar");
        
        btnProcesar.addActionListener(e -> procesarPedido());
        btnGuardar.addActionListener(e -> guardarPedido());
        btnExportarPDF.addActionListener(e -> exportarAPDF());
        btnCancelar.addActionListener(e -> limpiarPedido());
        
        buttonPanel.add(btnProcesar);
        buttonPanel.add(btnGuardar);
        buttonPanel.add(btnExportarPDF);
        buttonPanel.add(btnCancelar);
        
        // Organizar panel inferior
        bottomPanel.add(estrategiasPanel, BorderLayout.NORTH);
        bottomPanel.add(detallesScroll, BorderLayout.CENTER);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // ===== ENSAMBLAR TODO =====
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void cargarDatosDemo() {
        // Cargar clientes demo
        clienteRepo.save(new Cliente(1, "70123456", "Juan", "Pérez", 
            "juan@email.com", "Av. Principal 123", "999888777"));
        clienteRepo.save(new Cliente(2, "70876543", "María", "Gómez", 
            "maria@email.com", "Jr. Libertad 456", "988777666"));
        
        // Cargar productos demo (si no están ya cargados)
        if (productoRepo.findAll().isEmpty()) {
            CategoriaRepository catRepo = new MemoryCategoriaRepository();
            catRepo.save(new Categoria(1, "Laptops", "Computadoras portátiles"));
            
            productoRepo.save(new Producto(1, "Laptop Dell XPS 13", 
                "Laptop ultrabook", 4500.00, 20, catRepo.findById(1).orElse(null)));
            productoRepo.save(new Producto(2, "Mouse Logitech MX", 
                "Mouse inalámbrico", 150.00, 50, catRepo.findById(1).orElse(null)));
        }
    }
    
    private void actualizarCombos() {
        // Actualizar combo de clientes
        cmbClientes.removeAllItems();
        List<Cliente> clientes = clienteRepo.findAll();
        for (Cliente cliente : clientes) {
            cmbClientes.addItem(cliente);
        }
        
        // Actualizar combo de productos
        cmbProductos.removeAllItems();
        List<Producto> productos = productoRepo.findAll();
        for (Producto producto : productos) {
            cmbProductos.addItem(producto);
        }
    }
    
    private void crearNuevoPedido() {
        Cliente clienteSeleccionado = (Cliente) cmbClientes.getSelectedItem();
        if (clienteSeleccionado != null) {
            pedidoActual = pedidoService.crearPedido(clienteSeleccionado);
            txtDetalles.setText("Nuevo pedido creado para: " + clienteSeleccionado.getNombres());
            carritoSubject.limpiarCarrito();
        }
    }
    
    private void agregarAlCarrito() {
        Producto producto = (Producto) cmbProductos.getSelectedItem();
        Integer cantidad = (Integer) spnCantidad.getValue();
        
        if (producto != null && cantidad > 0) {
            DetallePedido detalle = new DetallePedido(producto, cantidad);
            carritoSubject.agregarItem(detalle);
            
            // También agregar al pedido actual
            pedidoService.agregarProducto(pedidoActual, detalle);
            
            spnCantidad.setValue(1);
        }
    }
    
    private void removerDelCarrito() {
        int selectedRow = tableCarrito.getSelectedRow();
        if (selectedRow >= 0) {
            String nombreProducto = (String) tableModel.getValueAt(selectedRow, 0);
            
            // Buscar el detalle correspondiente
            carritoSubject.getItems().stream()
                .filter(d -> d.getProducto().getNombre().equals(nombreProducto))
                .findFirst()
                .ifPresent(detalle -> {
                    carritoSubject.removerItem(detalle);
                    pedidoService.removerProducto(pedidoActual, detalle);
                });
        }
    }
    
    private void procesarPedido() {
        if (pedidoActual.getDetalles().isEmpty()) {
            JOptionPane.showMessageDialog(this, "El carrito está vacío", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int selectedStrategy = cmbEstrategias.getSelectedIndex();
        if (selectedStrategy >= 0) {
            CalculoPrecioStrategy estrategia = estrategiasPrecio.get(selectedStrategy);
            pedidoService.procesarPedido(pedidoActual, estrategia);
            
            txtDetalles.append("\n\nPedido procesado con estrategia: " + estrategia.getNombre());
            txtDetalles.append("\nTotal final: S/ " + pedidoActual.getTotal());
            
            JOptionPane.showMessageDialog(this, 
                "Pedido procesado exitosamente!\nTotal: S/ " + pedidoActual.getTotal(),
                "Procesado", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    private void guardarPedido() {
        if (pedidoActual.getDetalles().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay productos en el pedido", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        pedidoActual.setFecha(LocalDateTime.now());
        pedidoService.guardarPedido(pedidoActual);
        
        txtDetalles.append("\n\nPedido guardado con código: " + pedidoActual.getCodigo());
        txtDetalles.append("\nFecha: " + pedidoActual.getFecha());
        
        JOptionPane.showMessageDialog(this, 
            "Pedido guardado exitosamente!\nCódigo: " + pedidoActual.getCodigo(),
            "Guardado", JOptionPane.INFORMATION_MESSAGE);
        
        crearNuevoPedido();
    }
    
    private void exportarAPDF() {
        if (pedidoActual.getDetalles().isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay pedido para exportar", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        PedidoToPDFAdapter pdfAdapter = new PedidoToPDFAdapter(pedidoActual);
        String nombreArchivo = "Pedido_" + pedidoActual.getCodigo() + ".pdf";
        
        // Mostrar vista previa
        String contenido = pdfAdapter.generarPDF();
        JTextArea textArea = new JTextArea(contenido, 20, 50);
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        
        int option = JOptionPane.showConfirmDialog(this, scrollPane, 
            "Vista Previa PDF - ¿Desea guardar?", JOptionPane.YES_NO_OPTION);
        
        if (option == JOptionPane.YES_OPTION) {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setSelectedFile(new java.io.File(nombreArchivo));
            
            if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                pdfAdapter.guardarComoArchivo(fileChooser.getSelectedFile().getAbsolutePath());
                JOptionPane.showMessageDialog(this, "PDF guardado exitosamente");
            }
        }
    }
    
    private void limpiarPedido() {
        int confirm = JOptionPane.showConfirmDialog(this, 
            "¿Está seguro de cancelar el pedido actual? Se perderán los datos.",
            "Confirmar", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            crearNuevoPedido();
        }
    }
    
    // ===== IMPLEMENTACIÓN DE OBSERVER =====
    @Override
    public void actualizarCarrito(List<DetallePedido> items) {
        // Actualizar tabla
        tableModel.setRowCount(0);
        for (DetallePedido detalle : items) {
            Object[] row = {
                detalle.getProducto().getNombre(),
                String.format("S/ %.2f", detalle.getProducto().getPrecio()),
                detalle.getCantidad(),
                String.format("S/ %.2f", detalle.getSubtotal())
            };
            tableModel.addRow(row);
        }
    }
    
    @Override
    public void actualizarTotal(Double total) {
        lblTotal.setText(String.format("Total: S/ %.2f", total));
    }
}