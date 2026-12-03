package com.example.demo6.repositories.dao;


import com.example.demo6.repositories.entity.Cliente;

import java.util.List;

public interface ClienteRepository {
    List<Cliente> findAll();
    Cliente findById(Cliente cliente);
    void save(Cliente cliente);
    void delete(Cliente cliente);
}
