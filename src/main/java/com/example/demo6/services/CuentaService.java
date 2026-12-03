package com.example.demo6.services;

import com.example.demo6.models.dto.ClienteDTO;
import com.example.demo6.models.dto.CuentaDTO;

import java.util.List;

public interface CuentaService {

    List<CuentaDTO> findAllByCliente(ClienteDTO clienteDTO);
    CuentaDTO findById(CuentaDTO cuentaDTO);
    void save(CuentaDTO cuentaDTO);
    void delete(CuentaDTO cuentaDTO);
    }
