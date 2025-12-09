/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.ui.frames;

/**
 *
 * @author CARLOS
 */
 

import com.megoshop.facade.ReporteFacade;
import com.megoshop.repository.PedidoRepository;
import com.megoshop.repository.MemoryPedidoRepository;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class ReportesFrame extends JFrame {
    private final ReporteFacade reporteFacade;
    
    public ReportesFrame() {
        PedidoRepository pedidoRepo = new MemoryPedidoRepository();
        this.reporteFacade = new ReporteFacade(pedidoRepo);
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Reportes - MegoShop");
        setSize(600, 400);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Título
        JLabel lblTitle = new JLabel("SISTEMA DE REPORTES MEGOSHOP", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainPanel.add(lblTitle, gbc);
        
        // Reporte de ventas diarias
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Reporte Ventas Diarias:"), gbc);
        
        JSpinner spnFecha = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor editor = new JSpinner.DateEditor(spnFecha, "dd/MM/yyyy");
        spnFecha.setEditor(editor);
        spnFecha.setValue(java.util.Calendar.getInstance().getTime());
        gbc.gridx = 1;
        mainPanel.add(spnFecha, gbc);
        
        JButton btnGenerarDiario = new JButton("Generar Reporte Diario (PDF)");
        btnGenerarDiario.addActionListener(e -> {
            java.util.Date fecha = (java.util.Date) spnFecha.getValue();
            LocalDate localFecha = fecha.toInstant()
                .atZone(java.time.ZoneId.systemDefault())
                .toLocalDate();
            
            String archivo = reporteFacade.generarReporteVentasDiarias(localFecha);
            JOptionPane.showMessageDialog(this, 
                "Reporte generado: " + archivo + "\n(En producción se guardaría el archivo)",
                "Reporte Generado", JOptionPane.INFORMATION_MESSAGE);
        });
        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        mainPanel.add(btnGenerarDiario, gbc);
        
        // Separador
        JSeparator separator = new JSeparator();
        gbc.gridy = 3;
        mainPanel.add(separator, gbc);
        
        // Reporte mensual
        gbc.gridwidth = 1;
        gbc.gridy = 4;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Año:"), gbc);
        
        JSpinner spnAnio = new JSpinner(new SpinnerNumberModel(2024, 2000, 2100, 1));
        gbc.gridx = 1;
        mainPanel.add(spnAnio, gbc);
        
        gbc.gridy = 5;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Mes:"), gbc);
        
        String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
                         "Julio", "Agosto", "Setiembre", "Octubre", "Noviembre", "Diciembre"};
        JComboBox<String> cmbMes = new JComboBox<>(meses);
        cmbMes.setSelectedIndex(LocalDate.now().getMonthValue() - 1);
        gbc.gridx = 1;
        mainPanel.add(cmbMes, gbc);
        
        JButton btnGenerarMensual = new JButton("Generar Reporte Mensual (Excel)");
        btnGenerarMensual.addActionListener(e -> {
            int año = (Integer) spnAnio.getValue();
            int mes = cmbMes.getSelectedIndex() + 1;
            
            String archivo = reporteFacade.generarReporteMensual(año, mes);
            JOptionPane.showMessageDialog(this, 
                "Reporte mensual generado: " + archivo + "\n(En producción se guardaría el archivo Excel)",
                "Reporte Mensual", JOptionPane.INFORMATION_MESSAGE);
        });
        gbc.gridy = 6;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        mainPanel.add(btnGenerarMensual, gbc);
        
        add(mainPanel);
    }
}