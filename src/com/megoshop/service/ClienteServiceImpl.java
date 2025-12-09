/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.megoshop.service;

/**
 *
 * @author CARLOS
 */
 

import com.megoshop.domain.Cliente;
import com.megoshop.repository.ClienteRepository;
import com.megoshop.service.ClienteService;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

public class ClienteServiceImpl implements ClienteService {
    private final ClienteRepository clienteRepository;
    private static final Pattern DNI_PATTERN = Pattern.compile("^[0-9]{8}$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");
    
    public ClienteServiceImpl(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }
    
    @Override
    public Cliente registrarCliente(String dni, String nombres, String apellidos, 
                                   String email, String direccion, String telefono) {
        
        // Validaciones
        if (!validarDni(dni)) {
            throw new IllegalArgumentException("DNI inválido. Debe tener 8 dígitos");
        }
        
        if (clienteRepository.findByDni(dni).isPresent()) {
            throw new IllegalArgumentException("Ya existe un cliente con DNI: " + dni);
        }
        
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("Email inválido");
        }
        
        Cliente cliente = new Cliente();
        cliente.setDni(dni);
        cliente.setNombres(nombres);
        cliente.setApellidos(apellidos);
        cliente.setEmail(email);
        cliente.setDireccion(direccion);
        cliente.setTelefono(telefono);
        
        return clienteRepository.save(cliente);
    }
    
    @Override
    public Cliente actualizarCliente(Integer id, Cliente clienteActualizado) {
        return clienteRepository.findById(id)
            .map(clienteExistente -> {
                // No permitir cambiar DNI
                if (!clienteExistente.getDni().equals(clienteActualizado.getDni())) {
                    throw new IllegalArgumentException("No se puede cambiar el DNI de un cliente");
                }
                
                clienteExistente.setNombres(clienteActualizado.getNombres());
                clienteExistente.setApellidos(clienteActualizado.getApellidos());
                clienteExistente.setEmail(clienteActualizado.getEmail());
                clienteExistente.setDireccion(clienteActualizado.getDireccion());
                clienteExistente.setTelefono(clienteActualizado.getTelefono());
                
                return clienteRepository.update(clienteExistente);
            })
            .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado con ID: " + id));
    }
    
    @Override
    public Optional<Cliente> obtenerCliente(Integer id) {
        return clienteRepository.findById(id);
    }
    
    @Override
    public Optional<Cliente> obtenerClientePorDni(String dni) {
        return clienteRepository.findByDni(dni);
    }
    
    @Override
    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }
    
    @Override
    public List<Cliente> buscarClientesPorNombre(String nombre) {
        return clienteRepository.findByNombresContaining(nombre);
    }
    
    @Override
    public void eliminarCliente(Integer id) {
        clienteRepository.delete(id);
    }
    
    @Override
    public boolean validarDni(String dni) {
        return dni != null && DNI_PATTERN.matcher(dni).matches();
    }
}