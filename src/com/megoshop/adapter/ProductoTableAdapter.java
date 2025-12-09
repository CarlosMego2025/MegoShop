/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.adapter;

/**
 *
 * @author CARLOS
 */
 

import com.megoshop.domain.Producto;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ProductoTableAdapter extends AbstractTableModel {
    private final List<Producto> productos;
    private final String[] columnNames = {"ID", "Nombre", "Descripción", "Precio", "Stock", "Categoría"};
    
    public ProductoTableAdapter(List<Producto> productos) {
        this.productos = productos;
    }
    
    @Override
    public int getRowCount() {
        return productos.size();
    }
    
    @Override
    public int getColumnCount() {
        return columnNames.length;
    }
    
    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }
    
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Producto producto = productos.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> producto.getId();
            case 1 -> producto.getNombre();
            case 2 -> producto.getDescripcion();
            case 3 -> String.format("S/ %.2f", producto.getPrecio());
            case 4 -> producto.getStock();
            case 5 -> producto.getCategoria() != null ? producto.getCategoria().getNombre() : "Sin categoría";
            default -> null;
        };
    }
}