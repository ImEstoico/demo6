package com.example.demo6.models.dto;

import com.example.demo6.repositories.entity.Cliente;
import com.example.demo6.repositories.entity.Recomendacion;
import lombok.Data;
import lombok.ToString;

import java.io.Serial;
import java.io.Serializable;

@Data
public class RecomendacionDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private Long id;
    private String observaciones;

    @ToString.Exclude
    private ClienteDTO clienteDTO;

    public static RecomendacionDTO convertToDTO(Recomendacion recomendacion,
                                                ClienteDTO clienteDTO){
        RecomendacionDTO recomendacionDTO = new RecomendacionDTO();
        recomendacionDTO.setId(recomendacion.getId());
        recomendacionDTO.setObservaciones(recomendacion.getObservaciones());
        recomendacionDTO.setClienteDTO(clienteDTO);

        return recomendacionDTO;
    }

    public static Recomendacion convertToEntity(RecomendacionDTO recomendacionDTO,
                                                Cliente cliente){
        Recomendacion recomendacion = new Recomendacion();
        recomendacion.setId(recomendacionDTO.getId());
        recomendacion.setObservaciones(recomendacionDTO.getObservaciones());
        recomendacion.setCliente(cliente);

        return recomendacion;
    }
}

