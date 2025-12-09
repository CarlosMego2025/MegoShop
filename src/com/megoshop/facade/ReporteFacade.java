/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.facade;

/**
 *
 * @author CARLOS
 */
 

import com.megoshop.domain.Pedido;
import com.megoshop.factory.ReporteVentasBuilder;
import com.megoshop.repository.PedidoRepository;
import java.time.LocalDate;
import java.util.List;

public class ReporteFacade {
    private final PedidoRepository pedidoRepository;
    
    public ReporteFacade(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }
    
    public String generarReporteVentasDiarias(LocalDate fecha) {
        List<Pedido> pedidosDelDia = pedidoRepository.findByFecha(fecha);
        
        ReporteVentasBuilder.ReporteVentas reporte = new ReporteVentasBuilder()
            .setTitulo("Ventas del Día")
            .setFechaInicio(fecha)
            .setFechaFin(fecha)
            .setPedidos(pedidosDelDia)
            .setIncluirDetalles(true)
            .setFormato("PDF")
            .build();
        
        reporte.generar();
        return reporte.exportar();
    }
    
    public String generarReporteMensual(int año, int mes) {
        LocalDate inicio = LocalDate.of(año, mes, 1);
        LocalDate fin = inicio.withDayOfMonth(inicio.lengthOfMonth());
        
        // Filtramos manualmente (en un caso real, el repositorio tendría este método)
        List<Pedido> todosPedidos = pedidoRepository.findAll();
        List<Pedido> pedidosMensuales = todosPedidos.stream()
            .filter(p -> !p.getFecha().toLocalDate().isBefore(inicio) 
                      && !p.getFecha().toLocalDate().isAfter(fin))
            .toList();
        
        ReporteVentasBuilder.ReporteVentas reporte = new ReporteVentasBuilder()
            .setTitulo("Reporte Mensual " + mes + "/" + año)
            .setFechaInicio(inicio)
            .setFechaFin(fin)
            .setPedidos(pedidosMensuales)
            .setIncluirClientes(true)
            .setFormato("EXCEL")
            .build();
        
        reporte.generar();
        return reporte.exportar();
    }
}