/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.ui.frames;

/**
 *
 * @author CARLOS
 */
 

import com.megoshop.domain.Pedido;
import com.megoshop.domain.DetallePedido;
import com.megoshop.repository.MemoryPedidoRepository;
import com.megoshop.repository.PedidoRepository;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class HistorialPedidosFrame extends JFrame {
    private final PedidoRepository pedidoRepo;
    private JTable tablePedidos;
    private DefaultTableModel tableModel;
    
    public HistorialPedidosFrame() {
        this.pedidoRepo = new MemoryPedidoRepository();
        initComponents();
        cargarPedidos();
    }
    
    private void initComponents() {
        setTitle("Historial de Pedidos - MegoShop");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        
        // Panel principal
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Panel de filtros
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filterPanel.add(new JLabel("Filtrar por:"));
        
        JComboBox<String> cmbFiltro = new JComboBox<>(new String[]{"Todos", "Hoy", "Esta semana", "Este mes"});
        filterPanel.add(cmbFiltro);
        
        JButton btnFiltrar = new JButton("Filtrar");
        btnFiltrar.addActionListener(e -> aplicarFiltro(cmbFiltro.getSelectedIndex()));
        filterPanel.add(btnFiltrar);
        
        JButton btnRefrescar = new JButton("Refrescar");
        btnRefrescar.addActionListener(e -> cargarPedidos());
        filterPanel.add(btnRefrescar);
        
        // Tabla de pedidos
        String[] columnNames = {"Código", "Fecha", "Cliente", "Productos", "Subtotal", "IGV", "Total", "Estado"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tablePedidos = new JTable(tableModel);
        tablePedidos.setRowHeight(25);
        
        // Renderer para colores de estado
        tablePedidos.getColumnModel().getColumn(7).setCellRenderer(new EstadoCellRenderer());
        
        JScrollPane scrollPane = new JScrollPane(tablePedidos);
        
        // Panel de botones
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton btnVerDetalle = new JButton("Ver Detalle");
        JButton btnExportar = new JButton("Exportar a Excel");
        JButton btnCancelar = new JButton("Cancelar Pedido");
        
        btnVerDetalle.addActionListener(e -> verDetallePedido());
        btnExportar.addActionListener(e -> exportarExcel());
        btnCancelar.addActionListener(e -> cancelarPedido());
        
        buttonPanel.add(btnVerDetalle);
        buttonPanel.add(btnExportar);
        buttonPanel.add(btnCancelar);
        
        // Organizar componentes
        mainPanel.add(filterPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    // En el método cargarPedidos(), agregar esto:
private void cargarPedidos() {
    tableModel.setRowCount(0);
    List<Pedido> pedidos = pedidoRepo.findAll();
    
    // Ordenar por fecha (más recientes primero)
    pedidos.sort((p1, p2) -> p2.getFecha().compareTo(p1.getFecha()));
    
    for (Pedido pedido : pedidos) {
        int numProductos = pedido.getDetalles().size();
        String clienteNombre = pedido.getCliente() != null ? 
            pedido.getCliente().getNombres() + " " + pedido.getCliente().getApellidos() : "N/A";
        
        // Formatear fecha de manera más legible
        String fechaFormateada = pedido.getFecha().format(
            java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        
        Object[] row = {
            pedido.getCodigo(),
            fechaFormateada,
            clienteNombre,
            numProductos + " productos",
            String.format("S/ %.2f", pedido.getSubtotal()),
            String.format("S/ %.2f", pedido.getIgv()),
            String.format("S/ %.2f", pedido.getTotal()),
            pedido.getEstado()
        };
        tableModel.addRow(row);
    }
    
    // Mostrar mensaje si no hay pedidos
    if (pedidos.isEmpty()) {
        JOptionPane.showMessageDialog(this, 
            "No hay pedidos registrados.\nCree un nuevo pedido para comenzar.",
            "Sin pedidos", JOptionPane.INFORMATION_MESSAGE);
    }
}
    
    private void aplicarFiltro(int tipoFiltro) {
        // Implementación básica de filtros
        cargarPedidos(); // Por ahora carga todos
        JOptionPane.showMessageDialog(this, "Filtro aplicado (en una versión real filtraría por fecha)");
    }
    
    private void verDetallePedido() {
        int selectedRow = tablePedidos.getSelectedRow();
        if (selectedRow >= 0) {
            String codigo = (String) tableModel.getValueAt(selectedRow, 0);
            pedidoRepo.findByCodigo(codigo).ifPresent(this::mostrarDetallePedido);
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un pedido para ver su detalle");
        }
    }
    
    private void mostrarDetallePedido(Pedido pedido) {
        StringBuilder detalle = new StringBuilder();
        detalle.append("=== DETALLE DEL PEDIDO ===\n");
        detalle.append("Código: ").append(pedido.getCodigo()).append("\n");
        detalle.append("Fecha: ").append(pedido.getFecha()).append("\n");
        detalle.append("Cliente: ").append(pedido.getCliente()).append("\n");
        detalle.append("Estado: ").append(pedido.getEstado()).append("\n");
        detalle.append("\n--- PRODUCTOS ---\n");
        
        for (DetallePedido det : pedido.getDetalles()) {
            detalle.append(String.format("- %s x%d: S/ %.2f c/u = S/ %.2f\n",
                det.getProducto().getNombre(),
                det.getCantidad(),
                det.getProducto().getPrecio(),
                det.getSubtotal()));
        }
        
        detalle.append("\n--- TOTALES ---\n");
        detalle.append(String.format("Subtotal: S/ %.2f\n", pedido.getSubtotal()));
        detalle.append(String.format("IGV (18%%): S/ %.2f\n", pedido.getIgv()));
        detalle.append(String.format("TOTAL: S/ %.2f\n", pedido.getTotal()));
        
        JTextArea textArea = new JTextArea(detalle.toString(), 20, 50);
        textArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(textArea);
        
        JOptionPane.showMessageDialog(this, scrollPane, "Detalle del Pedido", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void exportarExcel() {
        JOptionPane.showMessageDialog(this, 
            "En una versión real, se exportaría a Excel usando Apache POI\n" +
            "Esta funcionalidad está simulada para demostración",
            "Exportar a Excel", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void cancelarPedido() {
        int selectedRow = tablePedidos.getSelectedRow();
        if (selectedRow >= 0) {
            String codigo = (String) tableModel.getValueAt(selectedRow, 0);
            int confirm = JOptionPane.showConfirmDialog(this, 
                "¿Está seguro de cancelar el pedido " + codigo + "?", 
                "Confirmar Cancelación", JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                pedidoRepo.findByCodigo(codigo).ifPresent(pedido -> {
                    pedido.setEstado("CANCELADO");
                    pedidoRepo.update(pedido);
                    cargarPedidos();
                    JOptionPane.showMessageDialog(this, "Pedido cancelado exitosamente");
                });
            }
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un pedido para cancelar");
        }
    }
    
    // Renderer personalizado para colorear estados
    private static class EstadoCellRenderer extends javax.swing.table.DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
            
            if (value != null) {
                String estado = value.toString();
                switch (estado) {
                    case "PENDIENTE":
                        c.setBackground(new Color(255, 255, 200)); // Amarillo claro
                        break;
                    case "PROCESADO":
                        c.setBackground(new Color(200, 255, 200)); // Verde claro
                        break;
                    case "CANCELADO":
                        c.setBackground(new Color(255, 200, 200)); // Rojo claro
                        break;
                    case "ENTREGADO":
                        c.setBackground(new Color(200, 230, 255)); // Azul claro
                        break;
                    default:
                        c.setBackground(Color.WHITE);
                }
            }
            
            return c;
        }
    }
}