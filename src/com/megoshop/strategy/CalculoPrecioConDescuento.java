/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.strategy;

/**
 *
 * @author CARLOS
 */
 

import com.megoshop.domain.Pedido;

public class CalculoPrecioConDescuento implements CalculoPrecioStrategy {
    private Double porcentajeDescuento;
    
    public CalculoPrecioConDescuento(Double porcentajeDescuento) {
        this.porcentajeDescuento = porcentajeDescuento;
    }
    
    @Override
    public Double calcularTotal(Pedido pedido) {
        pedido.calcularTotales();
        pedido.aplicarDescuento(porcentajeDescuento);
        return pedido.getTotal();
    }
    
    @Override
    public String getNombre() {
        return "DESCUENTO " + porcentajeDescuento + "%";
    }
}