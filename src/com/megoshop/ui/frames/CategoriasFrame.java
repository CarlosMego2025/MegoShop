/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.ui.frames;

/**
 *
 * @author CARLOS
 */
 

import com.megoshop.domain.Categoria;
import com.megoshop.repository.CategoriaRepository;
import com.megoshop.repository.MemoryCategoriaRepository;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CategoriasFrame extends JFrame {
    private final CategoriaRepository categoriaRepo;
    private JTable table;
    private DefaultTableModel tableModel;
    
    public CategoriasFrame() {
        this.categoriaRepo = new MemoryCategoriaRepository();
        initComponents();
        cargarCategoriasDemo();
        actualizarTabla();
    }
    
    private void initComponents() {
        setTitle("Gestión de Categorías");
        setSize(600, 400);
        setLocationRelativeTo(null);
        
        // Panel principal
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Panel de formulario
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        
        formPanel.add(new JLabel("Nombre:"));
        JTextField txtNombre = new JTextField();
        formPanel.add(txtNombre);
        
        formPanel.add(new JLabel("Descripción:"));
        JTextField txtDescripcion = new JTextField();
        formPanel.add(txtDescripcion);
        
        // Panel de botones del formulario
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton btnGuardar = new JButton("Guardar");
        JButton btnLimpiar = new JButton("Limpiar");
        
        btnGuardar.addActionListener(e -> {
            try {
                Categoria categoria = new Categoria();
                categoria.setNombre(txtNombre.getText());
                categoria.setDescripcion(txtDescripcion.getText());
                
                categoriaRepo.save(categoria);
                actualizarTabla();
                txtNombre.setText("");
                txtDescripcion.setText("");
                JOptionPane.showMessageDialog(this, "Categoría guardada exitosamente");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        
        btnLimpiar.addActionListener(e -> {
            txtNombre.setText("");
            txtDescripcion.setText("");
        });
        
        buttonPanel.add(btnGuardar);
        buttonPanel.add(btnLimpiar);
        formPanel.add(buttonPanel);
        formPanel.add(new JLabel()); // Espacio vacío
        
        // Tabla
        String[] columnNames = {"ID", "Nombre", "Descripción"};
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
        JButton btnEliminar = new JButton("Eliminar Seleccionada");
        btnEliminar.addActionListener(e -> eliminarCategoriaSeleccionada());
        tableButtonPanel.add(btnEliminar);
        
        // Organizar componentes
        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(tableButtonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void cargarCategoriasDemo() {
        if (categoriaRepo.findAll().isEmpty()) {
            categoriaRepo.save(new Categoria(1, "Laptops", "Computadoras portátiles"));
            categoriaRepo.save(new Categoria(2, "Smartphones", "Teléfonos inteligentes"));
            categoriaRepo.save(new Categoria(3, "Accesorios", "Accesorios para computadora"));
        }
    }
    
    private void actualizarTabla() {
        tableModel.setRowCount(0);
        List<Categoria> categorias = categoriaRepo.findAll();
        for (Categoria categoria : categorias) {
            Object[] row = {
                categoria.getId(),
                categoria.getNombre(),
                categoria.getDescripcion()
            };
            tableModel.addRow(row);
        }
    }
    
    private void eliminarCategoriaSeleccionada() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            int id = (Integer) tableModel.getValueAt(selectedRow, 0);
            categoriaRepo.delete(id);
            actualizarTabla();
            JOptionPane.showMessageDialog(this, "Categoría eliminada");
        }
    }
}