package com.example.demo6.services;

import com.example.demo6.models.dto.CuentaDTO;
import com.example.demo6.models.dto.MovimientoDTO;

import java.util.List;

public interface MovimientoService {
    List<MovimientoDTO> findAllByCuenta(CuentaDTO cuentaDTO);
    String transferir(MovimientoDTO movimientoDTO);
}
