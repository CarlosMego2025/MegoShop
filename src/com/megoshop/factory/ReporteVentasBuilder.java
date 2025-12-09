/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.factory;

/**
 *
 * @author CARLOS
 */
 

import com.megoshop.domain.Pedido;
import java.time.LocalDate;
import java.util.List;

public class ReporteVentasBuilder {
    private String titulo;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private List<Pedido> pedidos;
    private boolean incluirDetalles;
    private boolean incluirClientes;
    private String formato; // PDF, EXCEL, HTML
    
    public ReporteVentasBuilder setTitulo(String titulo) {
        this.titulo = titulo;
        return this;
    }
    
    public ReporteVentasBuilder setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
        return this;
    }
    
    public ReporteVentasBuilder setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
        return this;
    }
    
    public ReporteVentasBuilder setPedidos(List<Pedido> pedidos) {
        this.pedidos = pedidos;
        return this;
    }
    
    public ReporteVentasBuilder setIncluirDetalles(boolean incluirDetalles) {
        this.incluirDetalles = incluirDetalles;
        return this;
    }
    
    public ReporteVentasBuilder setIncluirClientes(boolean incluirClientes) {
        this.incluirClientes = incluirClientes;
        return this;
    }
    
    public ReporteVentasBuilder setFormato(String formato) {
        this.formato = formato;
        return this;
    }
    
    public ReporteVentas build() {
        return new ReporteVentas(titulo, fechaInicio, fechaFin, pedidos, 
                                incluirDetalles, incluirClientes, formato);
    }
    
    // Clase interna para el reporte
    public static class ReporteVentas {
        private final String titulo;
        private final LocalDate fechaInicio;
        private final LocalDate fechaFin;
        private final List<Pedido> pedidos;
        private final boolean incluirDetalles;
        private final boolean incluirClientes;
        private final String formato;
        
        public ReporteVentas(String titulo, LocalDate fechaInicio, LocalDate fechaFin, 
                           List<Pedido> pedidos, boolean incluirDetalles, 
                           boolean incluirClientes, String formato) {
            this.titulo = titulo;
            this.fechaInicio = fechaInicio;
            this.fechaFin = fechaFin;
            this.pedidos = pedidos;
            this.incluirDetalles = incluirDetalles;
            this.incluirClientes = incluirClientes;
            this.formato = formato;
        }
        
        public void generar() {
            System.out.println("Generando reporte: " + titulo);
            System.out.println("Período: " + fechaInicio + " a " + fechaFin);
            System.out.println("Total pedidos: " + pedidos.size());
            System.out.println("Formato: " + formato);
            
            Double totalVentas = pedidos.stream()
                .mapToDouble(Pedido::getTotal)
                .sum();
            System.out.println("Total ventas: S/ " + totalVentas);
        }
        
        public String exportar() {
            // Simulación de exportación
            if ("PDF".equalsIgnoreCase(formato)) {
                return "Reporte_" + titulo + ".pdf";
            } else if ("EXCEL".equalsIgnoreCase(formato)) {
                return "Reporte_" + titulo + ".xlsx";
            }
            return "Reporte_" + titulo + ".txt";
        }
    }
}
