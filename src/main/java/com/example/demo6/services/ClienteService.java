package com.example.demo6.services;

import com.example.demo6.models.dto.ClienteDTO;

import java.util.List;

public interface ClienteService {
    List<ClienteDTO> findAll();
    ClienteDTO findById(ClienteDTO clienteDTO);
    void save(ClienteDTO clienteDTO);
    void delete(ClienteDTO clienteDTO);
}
