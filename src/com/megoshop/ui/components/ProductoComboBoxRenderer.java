/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.ui.components;

/**
 *
 * @author CARLOS
 */
 

import com.megoshop.domain.Producto;
import javax.swing.*;
import java.awt.*;

public class ProductoComboBoxRenderer extends DefaultListCellRenderer {
    @Override
    public Component getListCellRendererComponent(JList<?> list, Object value, 
                                                  int index, boolean isSelected, 
                                                  boolean cellHasFocus) {
        super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
        
        if (value instanceof Producto producto) {
            String texto = String.format("%s - S/ %.2f (Stock: %d)", 
                producto.getNombre(), 
                producto.getPrecio(),
                producto.getStock());
            setText(texto);
            
            // Cambiar color si stock es bajo
            if (producto.getStock() < 5) {
                setForeground(Color.RED);
            } else if (producto.getStock() < 10) {
                setForeground(Color.ORANGE);
            }
        }
        
        return this;
    }
}