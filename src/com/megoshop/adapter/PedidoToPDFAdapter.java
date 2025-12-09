/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.adapter;

/**
 *
 * @author CARLOS
 */
 

import com.megoshop.domain.Pedido;
import com.megoshop.domain.DetallePedido;

public class PedidoToPDFAdapter {
    private final Pedido pedido;
    
    public PedidoToPDFAdapter(Pedido pedido) {
        this.pedido = pedido;
    }
    
    public String generarPDF() {
        StringBuilder pdf = new StringBuilder();
        pdf.append("=== COMPROBANTE DE VENTA MEGOSHOP ===\n");
        pdf.append("Código: ").append(pedido.getCodigo()).append("\n");
        pdf.append("Fecha: ").append(pedido.getFecha()).append("\n");
        pdf.append("Cliente: ").append(pedido.getCliente()).append("\n");
        pdf.append("Estado: ").append(pedido.getEstado()).append("\n");
        pdf.append("\n--- DETALLES ---\n");
        
        for (DetallePedido detalle : pedido.getDetalles()) {
            pdf.append(String.format("- %s x%d: S/ %.2f\n", 
                detalle.getProducto().getNombre(),
                detalle.getCantidad(),
                detalle.getSubtotal()));
        }
        
        pdf.append("\n--- TOTALES ---\n");
        pdf.append(String.format("Subtotal: S/ %.2f\n", pedido.getSubtotal()));
        pdf.append(String.format("IGV (18%%): S/ %.2f\n", pedido.getIgv()));
        pdf.append(String.format("TOTAL: S/ %.2f\n", pedido.getTotal()));
        
        if (pedido.getTipoDescuento() != null) {
            pdf.append("Descuento aplicado: ").append(pedido.getTipoDescuento()).append("\n");
        }
        
        pdf.append("\n=====================================\n");
        return pdf.toString();
    }
    
    public void guardarComoArchivo(String ruta) {
        String contenido = generarPDF();
        // En un caso real, usarías iText o Apache PDFBox
        System.out.println("Guardando PDF en: " + ruta);
        System.out.println(contenido);
    }
}
