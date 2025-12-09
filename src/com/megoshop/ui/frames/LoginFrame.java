/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.ui.frames;

/**
 *
 * @author CARLOS
 */
 
 

import com.megoshop.domain.Usuario;
import com.megoshop.repository.UsuarioRepository;
import com.megoshop.repository.MemoryUsuarioRepository;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private final UsuarioRepository usuarioRepo;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    
    public LoginFrame() {
        this.usuarioRepo = new MemoryUsuarioRepository();
        initComponents();
        cargarUsuariosDemo();
    }
    
    private void initComponents() {
        setTitle("MegoShop - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        
        JPanel mainPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        // Título
        JLabel lblTitle = new JLabel("MEGOSHOP LOGIN");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        mainPanel.add(lblTitle, gbc);
        
        // Usuario
        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Usuario:"), gbc);
        
        txtUsername = new JTextField(15);
        gbc.gridx = 1;
        mainPanel.add(txtUsername, gbc);
        
        // Contraseña
        gbc.gridy = 2;
        gbc.gridx = 0;
        mainPanel.add(new JLabel("Contraseña:"), gbc);
        
        txtPassword = new JPasswordField(15);
        gbc.gridx = 1;
        mainPanel.add(txtPassword, gbc);
        
        // Botones
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton btnLogin = new JButton("Ingresar");
        JButton btnCancel = new JButton("Salir");
        
        btnLogin.addActionListener(e -> login());
        btnCancel.addActionListener(e -> System.exit(0));
        
        buttonPanel.add(btnLogin);
        buttonPanel.add(btnCancel);
        
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        mainPanel.add(buttonPanel, gbc);
        
        // Credenciales demo
        JLabel lblDemo = new JLabel("Demo: admin / admin123");
        lblDemo.setFont(new Font("Arial", Font.ITALIC, 10));
        gbc.gridy = 4;
        mainPanel.add(lblDemo, gbc);
        
        add(mainPanel);
    }
    
    private void login() {
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());
        
        usuarioRepo.findAll().stream()
            .filter(u -> u.getUsername().equals(username) && u.getPassword().equals(password))
            .findFirst()
            .ifPresentOrElse(
                usuario -> {
                    JOptionPane.showMessageDialog(this, "Bienvenido " + usuario.getUsername());
                    new MainMenuFrame(usuario).setVisible(true);
                    dispose();
                },
                () -> JOptionPane.showMessageDialog(this, "Credenciales incorrectas", "Error", JOptionPane.ERROR_MESSAGE)
            );
    }
    
    private void cargarUsuariosDemo() {
        usuarioRepo.save(new Usuario(1, "admin", "admin123", "ADMIN"));
        usuarioRepo.save(new Usuario(2, "vendedor", "vendedor123", "VENDEDOR"));
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}