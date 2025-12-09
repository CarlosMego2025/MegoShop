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
import java.util.ArrayList;
import java.util.List;

public class CarritoSubject {
    private final List<CarritoObserver> observers = new ArrayList<>();
    private List<DetallePedido> items = new ArrayList<>();
    private Double total = 0.0;
    
    public void agregarObserver(CarritoObserver observer) {
        observers.add(observer);
    }
    
    public void removerObserver(CarritoObserver observer) {
        observers.remove(observer);
    }
    
    private void notificarObservers() {
        for (CarritoObserver observer : observers) {
            observer.actualizarCarrito(items);
            observer.actualizarTotal(total);
        }
    }
    
    public void agregarItem(DetallePedido item) {
        items.add(item);
        calcularTotal();
        notificarObservers();
    }
    
    public void removerItem(DetallePedido item) {
        items.remove(item);
        calcularTotal();
        notificarObservers();
    }
    
    public void limpiarCarrito() {
        items.clear();
        total = 0.0;
        notificarObservers();
    }
    
    private void calcularTotal() {
        total = items.stream()
            .mapToDouble(DetallePedido::getSubtotal)
            .sum();
    }
    
    public List<DetallePedido> getItems() {
        return new ArrayList<>(items);
    }
    
    public Double getTotal() {
        return total;
    }
}
