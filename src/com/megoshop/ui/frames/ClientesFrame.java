/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.ui.frames;

/**
 *
 * @author CARLOS
 */


import com.megoshop.domain.Cliente;
import com.megoshop.repository.ClienteRepository;
import com.megoshop.repository.MemoryClienteRepository;
 import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ClientesFrame extends JFrame {
    private final ClienteRepository clienteRepo;
    private JTable table;
    private DefaultTableModel tableModel;
    
    public ClientesFrame() {
        this.clienteRepo = new MemoryClienteRepository();
        initComponents();
        cargarClientesDemo();
        actualizarTabla();
    }
    
    private void initComponents() {
        setTitle("Gestión de Clientes");
        setSize(800, 500);
        setLocationRelativeTo(null);
        
        // Panel principal
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Panel de formulario
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        
        String[] labels = {"DNI:", "Nombres:", "Apellidos:", "Email:", "Dirección:", "Teléfono:"};
        JTextField[] campos = new JTextField[labels.length];
        
        for (int i = 0; i < labels.length; i++) {
            formPanel.add(new JLabel(labels[i]));
            campos[i] = new JTextField();
            formPanel.add(campos[i]);
        }
        
        // Panel de botones del formulario
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton btnGuardar = new JButton("Guardar");
        JButton btnLimpiar = new JButton("Limpiar");
        
        btnGuardar.addActionListener(e -> {
            try {
                Cliente cliente = new Cliente();
                cliente.setDni(campos[0].getText());
                cliente.setNombres(campos[1].getText());
                cliente.setApellidos(campos[2].getText());
                cliente.setEmail(campos[3].getText());
                cliente.setDireccion(campos[4].getText());
                cliente.setTelefono(campos[5].getText());
                
                clienteRepo.save(cliente);
                actualizarTabla();
                limpiarFormulario(campos);
                JOptionPane.showMessageDialog(this, "Cliente guardado exitosamente");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        btnLimpiar.addActionListener(e -> limpiarFormulario(campos));
        
        buttonPanel.add(btnGuardar);
        buttonPanel.add(btnLimpiar);
        formPanel.add(buttonPanel);
        formPanel.add(new JLabel()); // Espacio vacío
        
        // Tabla
        String[] columnNames = {"ID", "DNI", "Nombres", "Apellidos", "Email", "Teléfono"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        
        // Panel de botones de tabla
        JPanel tableButtonPanel = new JPanel();
        JButton btnEliminar = new JButton("Eliminar Seleccionado");
        JButton btnEditar = new JButton("Editar Seleccionado");
        
        btnEliminar.addActionListener(e -> eliminarClienteSeleccionado());
        btnEditar.addActionListener(e -> editarClienteSeleccionado(campos));
        
        tableButtonPanel.add(btnEditar);
        tableButtonPanel.add(btnEliminar);
        
        // Organizar componentes
        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(tableButtonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void cargarClientesDemo() {
        if (clienteRepo.findAll().isEmpty()) {
            clienteRepo.save(new Cliente(1, "70123456", "Juan", "Pérez", 
                "juan@email.com", "Av. Principal 123", "999888777"));
            clienteRepo.save(new Cliente(2, "70876543", "María", "Gómez", 
                "maria@email.com", "Jr. Libertad 456", "988777666"));
        }
    }
    
    private void actualizarTabla() {
        tableModel.setRowCount(0);
        List<Cliente> clientes = clienteRepo.findAll();
        for (Cliente cliente : clientes) {
            Object[] row = {
                cliente.getId(),
                cliente.getDni(),
                cliente.getNombres(),
                cliente.getApellidos(),
                cliente.getEmail(),
                cliente.getTelefono()
            };
            tableModel.addRow(row);
        }
    }
    
    private void eliminarClienteSeleccionado() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            int id = (Integer) tableModel.getValueAt(selectedRow, 0);
            clienteRepo.delete(id);
            actualizarTabla();
            JOptionPane.showMessageDialog(this, "Cliente eliminado");
        }
    }
    
    private void editarClienteSeleccionado(JTextField[] campos) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            int id = (Integer) tableModel.getValueAt(selectedRow, 0);
            clienteRepo.findById(id).ifPresent(cliente -> {
                campos[0].setText(cliente.getDni());
                campos[1].setText(cliente.getNombres());
                campos[2].setText(cliente.getApellidos());
                campos[3].setText(cliente.getEmail());
                campos[4].setText(cliente.getDireccion());
                campos[5].setText(cliente.getTelefono());
            });
        }
    }
    
    private void limpiarFormulario(JTextField[] campos) {
        for (JTextField campo : campos) {
            campo.setText("");
        }
    }
}