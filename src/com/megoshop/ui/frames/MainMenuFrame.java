package com.megoshop.ui.frames;

import com.megoshop.domain.Usuario;
import com.megoshop.ui.components.DashboardPanel;
import javax.swing.*;
import java.awt.*;

public class MainMenuFrame extends JFrame {
    private final Usuario usuario;
    private JPanel mainContentPanel;
    private CardLayout cardLayout;
    
    public MainMenuFrame(Usuario usuario) {
        this.usuario = usuario;
        initComponents();
        mostrarDashboard();
    }
    
    private void initComponents() {
        setTitle("MegoShop - Menú Principal (" + usuario.getUsername() + ")");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        
        // Panel principal con CardLayout para cambiar vistas
        cardLayout = new CardLayout();
        mainContentPanel = new JPanel(cardLayout);
        
        // Menú superior
        JMenuBar menuBar = new JMenuBar();
        
        JMenu menuCatalogos = new JMenu("Catálogos");
        JMenuItem itemProductos = new JMenuItem("📦 Productos");
        JMenuItem itemClientes = new JMenuItem("👥 Clientes");
        JMenuItem itemCategorias = new JMenuItem("📁 Categorías");
        
        itemProductos.addActionListener(e -> {
            ProductosFrame frame = new ProductosFrame();
            frame.setVisible(true);
        });
        itemClientes.addActionListener(e -> {
            ClientesFrame frame = new ClientesFrame();
            frame.setVisible(true);
        });
        itemCategorias.addActionListener(e -> {
            CategoriasFrame frame = new CategoriasFrame();
            frame.setVisible(true);
        });
        
        menuCatalogos.add(itemProductos);
        menuCatalogos.add(itemClientes);
        menuCatalogos.add(itemCategorias);
        
        JMenu menuVentas = new JMenu("Ventas");
        JMenuItem itemNuevoPedido = new JMenuItem("🛒 Nuevo Pedido");
        JMenuItem itemHistorial = new JMenuItem("📋 Historial de Pedidos");
        JMenuItem itemReportes = new JMenuItem("📊 Reportes");
        
        itemNuevoPedido.addActionListener(e -> {
            CrearPedidoFrame frame = new CrearPedidoFrame();
            frame.setVisible(true);
        });
        itemHistorial.addActionListener(e -> {
            HistorialPedidosFrame frame = new HistorialPedidosFrame();
            frame.setVisible(true);
        });
        itemReportes.addActionListener(e -> {
            ReportesFrame frame = new ReportesFrame();
            frame.setVisible(true);
        });
        
        menuVentas.add(itemNuevoPedido);
        menuVentas.add(itemHistorial);
        menuVentas.add(itemReportes);
        
        JMenu menuSistema = new JMenu("Sistema");
        JMenuItem itemDashboard = new JMenuItem("🏠 Dashboard");
        JMenuItem itemConfig = new JMenuItem("⚙ Configuración");
        JMenuItem itemSalir = new JMenuItem("🚪 Salir");
        
        itemDashboard.addActionListener(e -> mostrarDashboard());
        itemConfig.addActionListener(e -> {
            ConfiguracionFrame frame = new ConfiguracionFrame();
            frame.setVisible(true);
        });
        itemSalir.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this, 
                "¿Está seguro que desea salir?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
        
        menuSistema.add(itemDashboard);
        menuSistema.add(itemConfig);
        menuSistema.addSeparator();
        menuSistema.add(itemSalir);
        
        menuBar.add(menuCatalogos);
        menuBar.add(menuVentas);
        menuBar.add(menuSistema);
        setJMenuBar(menuBar);
        
        // Botón de Dashboard en toolbar
        JToolBar toolBar = new JToolBar();
        JButton btnDashboard = new JButton("🏠 Dashboard");
        btnDashboard.addActionListener(e -> mostrarDashboard());
        toolBar.add(btnDashboard);
        toolBar.addSeparator();
        
        JButton btnNuevoPedidoTool = new JButton("🛒 Nuevo Pedido");
        btnNuevoPedidoTool.addActionListener(e -> {
            CrearPedidoFrame frame = new CrearPedidoFrame();
            frame.setVisible(true);
        });
        toolBar.add(btnNuevoPedidoTool);
        
        add(toolBar, BorderLayout.NORTH);
        
        // Agregar DashboardPanel al CardLayout
        mainContentPanel.add(new DashboardPanel(), "dashboard");
        add(mainContentPanel, BorderLayout.CENTER);
        
        // Panel inferior
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusPanel.setBorder(BorderFactory.createEtchedBorder());
        
        JLabel lblStatus = new JLabel(" Usuario: " + usuario.getUsername() + 
                                     " | Rol: " + usuario.getRol() + 
                                     " | MegoShop v1.0");
        lblStatus.setFont(new Font("Arial", Font.PLAIN, 12));
        statusPanel.add(lblStatus, BorderLayout.WEST);
        
        JLabel lblFecha = new JLabel("Cargando...");
        lblFecha.setFont(new Font("Arial", Font.PLAIN, 12));
        statusPanel.add(lblFecha, BorderLayout.EAST);
        
        add(statusPanel, BorderLayout.SOUTH);
        
        // Timer para actualizar fecha
        new Timer(1000, e -> {
            lblFecha.setText(new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new java.util.Date()));
        }).start();
    }
    
    private void mostrarDashboard() {
        cardLayout.show(mainContentPanel, "dashboard");
        setTitle("MegoShop - Dashboard (" + usuario.getUsername() + ")");
    }
}