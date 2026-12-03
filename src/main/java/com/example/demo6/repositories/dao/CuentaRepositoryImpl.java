package com.example.demo6.repositories.dao;


import com.example.demo6.repositories.entity.Cliente;
import com.example.demo6.repositories.entity.Cuenta;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CuentaRepositoryImpl implements CuentaRepository {

    private static List<Cuenta> datos = new ArrayList<Cuenta>();


    @Override
    public List<Cuenta> findAllByCliente(Cliente cliente) {
        List<Cuenta> cuentasCliente = new ArrayList<Cuenta>();
        for (Cuenta cuenta : datos) {
            if (cuenta.getCliente().equals(cliente)) {
                cuentasCliente.add(cuenta);
            }
        }

        return cuentasCliente;
    }

    @Override
    public Cuenta findById(Cuenta cuenta) {
        int posicion = datos.indexOf(cuenta);
        return datos.get(posicion);
    }

    @Override
    public void save(Cuenta cuenta) {
        if (cuenta.getId() != null) {
            int posicion = datos.indexOf(cuenta);
            datos.set(posicion, cuenta);
        } else {
            Long id = datos.isEmpty() ? 1L : datos.getLast().getId() + 1;
            cuenta.setId(id);
            datos.add(cuenta);
        }
    }

    @Override
    public void delete(Cuenta cuenta) {
        int posicion = datos.indexOf(cuenta);
        datos.remove(posicion);
    }
}