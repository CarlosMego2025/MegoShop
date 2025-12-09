/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.repository;

/**
 *
 * @author CARLOS
 */
 
import com.megoshop.domain.Cliente;
import com.megoshop.repository.ClienteRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

public class MemoryClienteRepository implements ClienteRepository {
    private final List<Cliente> clientes = new ArrayList<>();
    private final AtomicInteger idGenerator = new AtomicInteger(1);
    
    @Override
    public Cliente save(Cliente cliente) {
        if (cliente.getId() == null) {
            cliente.setId(idGenerator.getAndIncrement());
        } else {
            delete(cliente.getId());
        }
        clientes.add(cliente);
        return cliente;
    }
    
    @Override
    public Optional<Cliente> findById(Integer id) {
        return clientes.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }
    
    @Override
    public List<Cliente> findAll() {
        return new ArrayList<>(clientes);
    }
    
    @Override
    public void delete(Integer id) {
        clientes.removeIf(c -> c.getId().equals(id));
    }
    
    @Override
    public Cliente update(Cliente cliente) {
        return save(cliente);
    }
    
    @Override
    public Optional<Cliente> findByDni(String dni) {
        return clientes.stream()
                .filter(c -> c.getDni().equals(dni))
                .findFirst();
    }
    
    @Override
    public List<Cliente> findByNombresContaining(String keyword) {
        return clientes.stream()
                .filter(c -> c.getNombres().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }
    
    @Override
    public List<Cliente> findByApellidosContaining(String keyword) {
        return clientes.stream()
                .filter(c -> c.getApellidos().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }
    
    @Override
    public Optional<Cliente> findByEmail(String email) {
        return clientes.stream()
                .filter(c -> c.getEmail().equalsIgnoreCase(email))
                .findFirst();
    }
}
