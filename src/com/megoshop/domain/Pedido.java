/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
 
/**
 *
 * @author CARLOS
 */
package com.megoshop.domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private Integer id;
    private String codigo; // Ej: PED-001
    private Cliente cliente;
    private LocalDateTime fecha;
    private String estado; // PENDIENTE, PAGADO, ENTREGADO, CANCELADO
    private List<DetallePedido> detalles;
    private Double subtotal;
    private Double igv;
    private Double total;
    private String tipoDescuento; // NINGUNO, PROMOCION, CLIENTE_FRECUENTE

    public Pedido() {
        this.detalles = new ArrayList<>();
        this.fecha = LocalDateTime.now();
        this.estado = "PENDIENTE";
    }
    // Getters y Setters...
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public List<DetallePedido> getDetalles() { return detalles; }
    public void setDetalles(List<DetallePedido> detalles) { this.detalles = detalles; }
    public Double getSubtotal() { return subtotal; }
    public Double getIgv() { return igv; }
    public Double getTotal() { return total; }
    public String getTipoDescuento() { return tipoDescuento; }
    public void setTipoDescuento(String tipoDescuento) { this.tipoDescuento = tipoDescuento; }
    
    // Métodos de negocio (GRASP: Information Expert)
    public void agregarDetalle(DetallePedido detalle) {
        this.detalles.add(detalle);
        calcularTotales();
    }
    
    public void removerDetalle(DetallePedido detalle) {
        this.detalles.remove(detalle);
        calcularTotales();
    }
    
    public void calcularTotales() {
        this.subtotal = 0.0;
        for (DetallePedido det : detalles) {
            this.subtotal += det.getSubtotal();
        }
        // IGV fijo 18%
        this.igv = this.subtotal * 0.18;
        this.total = this.subtotal + this.igv;
    }
    
    public void aplicarDescuento(Double porcentaje) {
        if (porcentaje > 0 && porcentaje <= 100) {
            Double descuento = this.subtotal * (porcentaje / 100);
            this.total = (this.subtotal - descuento) + this.igv;
        }
    }
}