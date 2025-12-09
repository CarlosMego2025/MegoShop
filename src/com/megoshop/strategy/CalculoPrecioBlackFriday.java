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

public class CalculoPrecioBlackFriday implements CalculoPrecioStrategy {
    @Override
    public Double calcularTotal(Pedido pedido) {
        pedido.calcularTotales();
        // Black Friday: 30% descuento + IGV reducido 10%
        Double descuento = pedido.getSubtotal() * 0.30;
        Double igvReducido = (pedido.getSubtotal() - descuento) * 0.10;
        return (pedido.getSubtotal() - descuento) + igvReducido;
    }
    
    @Override
    public String getNombre() {
        return "BLACK FRIDAY";
    }
}
