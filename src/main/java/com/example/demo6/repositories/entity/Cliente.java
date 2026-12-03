package com.example.demo6.repositories.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Data
@Entity
@Table(name="clientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nif")
    private String nif;

    @Column(name = "nombre")
    private String nombre;
    private String apellidos;

    @Column(name = "claveseguridad")
    private String claveSeguridad;
    private String email;

    @OneToOne(fetch = FetchType.LAZY,cascade = CascadeType.ALL,mappedBy ="cliente")
    @ToString.Exclude
    private Recomendacion recomendacion;


    @ToString.Exclude
    private List<Cuenta> listaCuentas;

    public Cliente() {
        super();
        this.recomendacion = new Recomendacion();
        this.listaCuentas = new ArrayList<Cuenta>();
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Cliente other = (Cliente) obj;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}


