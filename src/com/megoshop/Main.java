/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author CARLOS
 */
package com.megoshop;

import com.megoshop.config.DataInitializer;
import com.megoshop.ui.frames.LoginFrame;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Inicializar datos demo
        DataInitializer.initializeDemoData();
        
        // Configurar el look and feel de sistema
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Error configurando Look and Feel: " + e.getMessage());
        }
        
        // Ejecutar la aplicación
        SwingUtilities.invokeLater(() -> {
            try {
                LoginFrame loginFrame = new LoginFrame();
                loginFrame.setVisible(true);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, 
                    "Error al iniciar la aplicación:\n" + e.getMessage(), 
                    "Error", JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
            }
        });
    }
}
