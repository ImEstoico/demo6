package com.example.demo6.repositories.dao;


import com.example.demo6.repositories.entity.Cliente;
import com.example.demo6.repositories.entity.Cuenta;

import java.util.List;

public interface CuentaRepository {
    List<Cuenta> findAllByCliente(Cliente cliente);
    Cuenta findById(Cuenta cuenta);
    void save(Cuenta cuenta);
    void delete(Cuenta cuenta);
}
