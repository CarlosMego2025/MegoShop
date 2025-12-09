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

public interface CalculoPrecioStrategy {
    Double calcularTotal(Pedido pedido);
    String getNombre();
}