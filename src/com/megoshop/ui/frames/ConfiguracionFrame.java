/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.ui.frames;

/**
 *
 * @author CARLOS
 */
 

import com.megoshop.config.AppConfig;
import javax.swing.*;
import java.awt.*;

public class ConfiguracionFrame extends JFrame {
    private final AppConfig config;
    
    public ConfiguracionFrame() {
        this.config = AppConfig.getInstance();
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Configuración - MegoShop");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Panel principal
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Panel de configuración
        JPanel configPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        
        // Título
        JLabel lblTitle = new JLabel("Configuración del Sistema", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        configPanel.add(lblTitle, gbc);
        
        // Nombre de la empresa
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        configPanel.add(new JLabel("Nombre de Empresa:"), gbc);
        
        JTextField txtEmpresa = new JTextField(config.getCompanyName(), 20);
        gbc.gridx = 1;
        configPanel.add(txtEmpresa, gbc);
        
        // RUC
        gbc.gridy = 2;
        gbc.gridx = 0;
        configPanel.add(new JLabel("RUC:"), gbc);
        
        JTextField txtRuc = new JTextField(config.getCompanyRuc(), 20);
        gbc.gridx = 1;
        configPanel.add(txtRuc, gbc);
        
        // Moneda
        gbc.gridy = 3;
        gbc.gridx = 0;
        configPanel.add(new JLabel("Moneda:"), gbc);
        
        JComboBox<String> cmbMoneda = new JComboBox<>(new String[]{"PEN", "USD", "EUR"});
        cmbMoneda.setSelectedItem(config.getDefaultCurrency());
        gbc.gridx = 1;
        configPanel.add(cmbMoneda, gbc);
        
        // IGV
        gbc.gridy = 4;
        gbc.gridx = 0;
        configPanel.add(new JLabel("Porcentaje IGV (%):"), gbc);
        
        JSpinner spnIGV = new JSpinner(new SpinnerNumberModel(config.getIgvRate() * 100, 0, 100, 1));
        gbc.gridx = 1;
        configPanel.add(spnIGV, gbc);
        
        // Panel de botones
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton btnGuardar = new JButton("Guardar Configuración");
        JButton btnRestaurar = new JButton("Restaurar Valores por Defecto");
        JButton btnCerrar = new JButton("Cerrar");
        
        btnGuardar.addActionListener(e -> guardarConfiguracion(txtEmpresa, txtRuc, cmbMoneda, spnIGV));
        btnRestaurar.addActionListener(e -> restaurarValoresPorDefecto(txtEmpresa, txtRuc, cmbMoneda, spnIGV));
        btnCerrar.addActionListener(e -> dispose());
        
        buttonPanel.add(btnGuardar);
        buttonPanel.add(btnRestaurar);
        buttonPanel.add(btnCerrar);
        
        // Organizar componentes
        mainPanel.add(configPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
    }
    
    private void guardarConfiguracion(JTextField txtEmpresa, JTextField txtRuc, 
                                     JComboBox<String> cmbMoneda, JSpinner spnIGV) {
        try {
            config.setCompanyName(txtEmpresa.getText());
            config.setCompanyRuc(txtRuc.getText());
            config.setDefaultCurrency((String) cmbMoneda.getSelectedItem());
            
            double igvPorcentaje = (Double) spnIGV.getValue();
            config.setIgvRate(igvPorcentaje / 100);
            
            JOptionPane.showMessageDialog(this, 
                "Configuración guardada exitosamente.\n" +
                "Los cambios se aplicarán en el próximo inicio de sesión.",
                "Configuración Guardada", JOptionPane.INFORMATION_MESSAGE);
            
            // Mostrar configuración actual
            config.printConfig();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error al guardar configuración: " + e.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void restaurarValoresPorDefecto(JTextField txtEmpresa, JTextField txtRuc,
                                           JComboBox<String> cmbMoneda, JSpinner spnIGV) {
        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de restaurar los valores por defecto?\n" +
            "Se perderán los cambios no guardados.",
            "Confirmar Restauración", JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            txtEmpresa.setText("MegoShop E.I.R.L.");
            txtRuc.setText("20123456789");
            cmbMoneda.setSelectedItem("PEN");
            spnIGV.setValue(18.0);
        }
    }
}
