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
import com.megoshop.repository.PedidoRepository;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

public class MemoryPedidoRepository implements PedidoRepository {
    private final List<Pedido> pedidos = new ArrayList<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);
    
    @Override
    public Pedido save(Pedido pedido) {
        if (pedido.getId() == null) {
            pedido.setId(idGenerator.getAndIncrement());
            // Generar código automático
            pedido.setCodigo("PED-" + String.format("%03d", pedido.getId()));
        } else {
            delete(pedido.getId());
        }
        pedidos.add(pedido);
        return pedido;
    }
    
    @Override
    public Optional<Pedido> findById(Integer id) {
        return pedidos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }
    
    @Override
    public List<Pedido> findAll() {
        return new ArrayList<>(pedidos);
    }
    
    @Override
    public void delete(Integer id) {
        pedidos.removeIf(p -> p.getId().equals(id));
    }
    
    @Override
    public Pedido update(Pedido pedido) {
        return save(pedido);
    }
    
    @Override
    public List<Pedido> findByFecha(LocalDate fecha) {
        return pedidos.stream()
                .filter(p -> p.getFecha().toLocalDate().equals(fecha))
                .toList();
    }
    
    @Override
    public List<Pedido> findByClienteId(Integer clienteId) {
        return pedidos.stream()
                .filter(p -> p.getCliente() != null && p.getCliente().getId().equals(clienteId))
                .toList();
    }
    
    @Override
    public Optional<Pedido> findByCodigo(String codigo) {
        return pedidos.stream()
                .filter(p -> p.getCodigo().equalsIgnoreCase(codigo))
                .findFirst();
    }
}