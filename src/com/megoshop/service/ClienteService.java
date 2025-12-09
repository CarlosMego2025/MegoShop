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
import java.util.List;
import java.util.Optional;

public interface ClienteService {
    Cliente registrarCliente(String dni, String nombres, String apellidos, 
                           String email, String direccion, String telefono);
    Cliente actualizarCliente(Integer id, Cliente cliente);
    Optional<Cliente> obtenerCliente(Integer id);
    Optional<Cliente> obtenerClientePorDni(String dni);
    List<Cliente> listarClientes();
    List<Cliente> buscarClientesPorNombre(String nombre);
    void eliminarCliente(Integer id);
    boolean validarDni(String dni);
}