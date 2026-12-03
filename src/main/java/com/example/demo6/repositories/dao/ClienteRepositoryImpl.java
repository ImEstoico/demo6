package com.example.demo6.repositories.dao;


import com.example.demo6.repositories.entity.Cliente;
import com.example.demo6.repositories.entity.Cuenta;
import com.example.demo6.repositories.entity.Recomendacion;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ClienteRepositoryImpl implements ClienteRepository {

    private static List<Cliente> datos = new ArrayList<Cliente>();

    static {
        // --- CLIENTE 1: Antonio López ---
        Cliente c1 = new Cliente();
        c1.setId(1L);
        c1.setNombre("Antonio");
        c1.setApellidos("López");
        c1.setNif("11111111A");
        c1.setEmail("antonio.lopez@prueba.com");
        c1.setClaveSeguridad("12345");

        Recomendacion r1 = new Recomendacion();
        r1.setId(1L);
        r1.setObservaciones("No tiene ninguna");
        r1.setCliente(c1);
        c1.setRecomendacion(r1);

        // Cuentas de Antonio
        Cuenta cu1 = new Cuenta();
        cu1.setId(101L);
        cu1.setBanco("2100");
        cu1.setSucursal("0418");
        cu1.setDc("45");
        cu1.setNumeroCuenta("0200051332");
        cu1.setSaldoActual(1520.75);
        cu1.setCliente(c1);

        Cuenta cu2 = new Cuenta();
        cu2.setId(102L);
        cu2.setBanco("0049");
        cu2.setSucursal("1500");
        cu2.setDc("05");
        cu2.setNumeroCuenta("1234567890");
        cu2.setSaldoActual(300.00);
        cu2.setCliente(c1);

        // Si tienes una lista de cuentas dentro de Cliente, podrías añadirlas así:
        // c1.setCuentas(List.of(cu1, cu2));

        datos.add(c1);


        // --- CLIENTE 2: Belen Cuenca ---
        Cliente c2 = new Cliente();
        c2.setId(2L);
        c2.setNombre("Belen");
        c2.setApellidos("Cuenca");
        c2.setNif("22222222B");
        c2.setEmail("belen.cuenca@prueba.com");
        c2.setClaveSeguridad("67890");

        Recomendacion r2 = new Recomendacion();
        r2.setId(2L);
        r2.setObservaciones("Muy recomendada");
        r2.setCliente(c2);
        c2.setRecomendacion(r2);

        // Cuentas de Belén
        Cuenta cu3 = new Cuenta();
        cu3.setId(103L);
        cu3.setBanco("0182");
        cu3.setSucursal("2370");
        cu3.setDc("41");
        cu3.setNumeroCuenta("0201504830");
        cu3.setSaldoActual(12850.40);
        cu3.setCliente(c2);

        datos.add(c2);


        // --- CLIENTE 3: Juan Pérez ---
        Cliente c3 = new Cliente();
        c3.setId(3L);
        c3.setNombre("Juan");
        c3.setApellidos("Pérez");
        c3.setNif("33333333C");
        c3.setEmail("juan.perez@prueba.com");
        c3.setClaveSeguridad("02468");

        Recomendacion r3 = new Recomendacion();
        r3.setId(3L);
        r3.setObservaciones("Sin comentarios");
        r3.setCliente(c3);
        c3.setRecomendacion(r3);

        datos.add(c3);


        // --- CLIENTE 4: María Rodríguez ---
        Cliente c4 = new Cliente();
        c4.setId(4L);
        c4.setNombre("María");
        c4.setApellidos("Rodríguez");
        c4.setNif("44444444D");
        c4.setEmail("maria.rodriguez@prueba.com");
        c4.setClaveSeguridad("13579");

        Recomendacion r4 = new Recomendacion();
        r4.setId(4L);
        r4.setObservaciones("Le encanta The Mandalorian");
        r4.setCliente(c4);
        c4.setRecomendacion(r4);

        // Cuentas de María
        Cuenta cu4 = new Cuenta();
        cu4.setId(104L);
        cu4.setBanco("2085");
        cu4.setSucursal("0103");
        cu4.setDc("92");
        cu4.setNumeroCuenta("0300731702");
        cu4.setSaldoActual(87.10);
        cu4.setCliente(c4);

        datos.add(c4);


        // --- CLIENTE 5: Juan Gómez-Jurado ---
        Cliente c5 = new Cliente();
        c5.setId(5L);
        c5.setNombre("Juan");
        c5.setApellidos("Gómez-Jurado");
        c5.setNif("55555555E");
        c5.setEmail("juan.gomez-jurado@prueba.com");
        c5.setClaveSeguridad("98765");

        Recomendacion r5 = new Recomendacion();
        r5.setId(5L);
        r5.setObservaciones("Escritor famoso");
        r5.setCliente(c5);
        c5.setRecomendacion(r5);

        datos.add(c5);
    }

    @Override
    public List<Cliente> findAll() {
        return datos;
    }

    @Override
    public Cliente findById(Cliente cliente) {
        int posicion = datos.indexOf(cliente);
        return datos.get(posicion);
    }

    @Override
    public void save(Cliente cliente) {
        if (cliente.getId() != null) {
            int posicion = datos.indexOf(cliente);
            datos.set(posicion, cliente);
        } else {
            long id = 1L;
            if (!datos.isEmpty()) {
                id = datos.getLast().getId() + 1;
            }
            cliente.setId(id);
            if (cliente.getRecomendacion() != null) {
                cliente.getRecomendacion().setId(id);
            }
            datos.add(cliente);
        }
    }

    @Override
    public void delete(Cliente cliente) {
        datos.remove(cliente);
    }
}