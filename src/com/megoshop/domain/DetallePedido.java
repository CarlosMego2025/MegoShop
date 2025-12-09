/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
 

/**
 *
 * @author CARLOS
 */

package com.megoshop.domain;

public class DetallePedido {
    private Producto producto;
    private Integer cantidad;
    private Double subtotal; // producto.precio * cantidad

    public DetallePedido() {}
    public DetallePedido(Producto producto, Integer cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.subtotal = producto.getPrecio() * cantidad;
    }
    // Getters y Setters...
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { 
        this.producto = producto;
        calcularSubtotal();
    }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { 
        this.cantidad = cantidad; 
        calcularSubtotal();
    }
    public Double getSubtotal() { return subtotal; }
    
    private void calcularSubtotal() {
        if (producto != null && cantidad != null) {
            this.subtotal = producto.getPrecio() * cantidad;
        }
    }
}