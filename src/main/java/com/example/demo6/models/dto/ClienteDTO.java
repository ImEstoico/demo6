package com.example.demo6.models.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.example.demo6.repositories.entity.Cliente;
import com.example.demo6.repositories.entity.Cuenta;
import com.example.demo6.repositories.entity.Recomendacion;

import lombok.Data;
import lombok.ToString;

@Data
public class ClienteDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long id;
    private String nif;
    private String nombre;
    private String apellidos;
    private String claveSeguridad;
    private String email;
    @ToString.Exclude
    private RecomendacionDTO recomendacionDTO;
    @ToString.Exclude
    private List<CuentaDTO> listaCuentasDTO;

    // Convertir una entidad a un DTO
    public static ClienteDTO convertToDTO(Cliente cliente) {

        ClienteDTO clienteDTO = new ClienteDTO();
        clienteDTO.setId(cliente.getId());
        clienteDTO.setNif(cliente.getNif());
        clienteDTO.setNombre(cliente.getNombre());
        clienteDTO.setApellidos(cliente.getApellidos());
        clienteDTO.setClaveSeguridad(cliente.getClaveSeguridad());
        clienteDTO.setEmail(cliente.getEmail());

        RecomendacionDTO rec = RecomendacionDTO.convertToDTO(cliente.getRecomendacion(), clienteDTO);
        clienteDTO.setRecomendacionDTO(rec);

        // Cargamos la lista de cuentas
        for (int i = 0; i < cliente.getListaCuentas().size(); i++) {
            CuentaDTO cuentadto = CuentaDTO.convertToDTO(cliente.getListaCuentas().get(i), clienteDTO);
            clienteDTO.getListaCuentasDTO().add(cuentadto);
        }

        return clienteDTO;
    }

    // Convertir un DTO a una entidad
    public static Cliente convertToEntity(ClienteDTO clienteDTO) {

        Cliente cliente = new Cliente();
        cliente.setId(clienteDTO.getId());
        cliente.setNif(clienteDTO.getNif());
        cliente.setNombre(clienteDTO.getNombre());
        cliente.setApellidos(clienteDTO.getApellidos());
        cliente.setClaveSeguridad(clienteDTO.getClaveSeguridad());
        cliente.setEmail(clienteDTO.getEmail());

        Recomendacion rec = RecomendacionDTO.convertToEntity(clienteDTO.getRecomendacionDTO(), cliente);
        cliente.setRecomendacion(rec);

        // Cargamos la lista de cuentas
        for (int i = 0; i < clienteDTO.getListaCuentasDTO().size(); i++) {
            Cuenta cuenta = CuentaDTO.convertToEntity(clienteDTO.getListaCuentasDTO().get(i));
            cliente.getListaCuentas().add(cuenta);
        }

        return cliente;
    }

    // Constructor vacio
    public ClienteDTO() {
        super();
        this.recomendacionDTO = new RecomendacionDTO();
        this.listaCuentasDTO = new ArrayList<CuentaDTO>();
    }
}
