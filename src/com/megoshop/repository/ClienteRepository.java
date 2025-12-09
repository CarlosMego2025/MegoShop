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
import java.util.List;
import java.util.Optional;

public interface ClienteRepository extends Repository<Cliente, Integer> {
    Optional<Cliente> findByDni(String dni);
    List<Cliente> findByNombresContaining(String keyword);
    List<Cliente> findByApellidosContaining(String keyword);
    Optional<Cliente> findByEmail(String email);
}