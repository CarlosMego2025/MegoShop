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

public class CalculoPrecioRegular implements CalculoPrecioStrategy {
    @Override
    public Double calcularTotal(Pedido pedido) {
        pedido.calcularTotales(); // Calcula subtotal + IGV 18%
        return pedido.getTotal();
    }
    
    @Override
    public String getNombre() {
        return "PRECIO REGULAR";
    }
}
