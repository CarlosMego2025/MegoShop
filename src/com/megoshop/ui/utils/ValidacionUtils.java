/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.ui.utils;

/**
 *
 * @author CARLOS
 */
 

import javax.swing.*;
import java.awt.*;
import java.util.regex.Pattern;

public class ValidacionUtils {
    private static final Pattern EMAIL_PATTERN = 
        Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");
    private static final Pattern DNI_PATTERN = 
        Pattern.compile("^[0-9]{8}$");
    private static final Pattern TELEFONO_PATTERN = 
        Pattern.compile("^[0-9]{9}$");
    
    public static boolean validarCampoNoVacio(JTextField campo, String nombreCampo) {
        if (campo.getText().trim().isEmpty()) {
            mostrarError(campo, nombreCampo + " no puede estar vacío");
            return false;
        }
        return true;
    }
    
    public static boolean validarNumeroPositivo(JTextField campo, String nombreCampo) {
        try {
            double valor = Double.parseDouble(campo.getText());
            if (valor <= 0) {
                mostrarError(campo, nombreCampo + " debe ser mayor a 0");
                return false;
            }
            return true;
        } catch (NumberFormatException e) {
            mostrarError(campo, nombreCampo + " debe ser un número válido");
            return false;
        }
    }
    
    public static boolean validarEnteroPositivo(JTextField campo, String nombreCampo) {
        try {
            int valor = Integer.parseInt(campo.getText());
            if (valor <= 0) {
                mostrarError(campo, nombreCampo + " debe ser mayor a 0");
                return false;
            }
            return true;
        } catch (NumberFormatException e) {
            mostrarError(campo, nombreCampo + " debe ser un número entero válido");
            return false;
        }
    }
    
    public static boolean validarEmail(JTextField campo) {
        if (!EMAIL_PATTERN.matcher(campo.getText()).matches()) {
            mostrarError(campo, "Email inválido");
            return false;
        }
        return true;
    }
    
    public static boolean validarDNI(JTextField campo) {
        if (!DNI_PATTERN.matcher(campo.getText()).matches()) {
            mostrarError(campo, "DNI debe tener 8 dígitos");
            return false;
        }
        return true;
    }
    
    public static boolean validarTelefono(JTextField campo) {
        if (!TELEFONO_PATTERN.matcher(campo.getText()).matches()) {
            mostrarError(campo, "Teléfono debe tener 9 dígitos");
            return false;
        }
        return true;
    }
    
    private static void mostrarError(JTextField campo, String mensaje) {
        campo.setBackground(new Color(255, 200, 200));
        campo.setToolTipText(mensaje);
        JOptionPane.showMessageDialog(campo.getParent(), mensaje, "Error de Validación", 
                                    JOptionPane.ERROR_MESSAGE);
    }
    
    public static void limpiarError(JTextField campo) {
        campo.setBackground(Color.WHITE);
        campo.setToolTipText(null);
    }
}
