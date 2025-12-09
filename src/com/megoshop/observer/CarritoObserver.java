/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.observer;

/**
 *
 * @author CARLOS
 */
 

import com.megoshop.domain.DetallePedido;
import java.util.List;

public interface CarritoObserver {
    void actualizarCarrito(List<DetallePedido> items);
    void actualizarTotal(Double total);
}
