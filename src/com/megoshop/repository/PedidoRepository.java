/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.repository;

/**
 *
 * @author CARLOS
 */
 

import com.megoshop.domain.Pedido;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PedidoRepository extends Repository<Pedido, Integer> {
    List<Pedido> findByFecha(LocalDate fecha);
    List<Pedido> findByClienteId(Integer clienteId);
    Optional<Pedido> findByCodigo(String codigo);
}
