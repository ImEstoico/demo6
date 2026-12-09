package com.example.demo6.controllers;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import com.example.demo6.models.dto.ClienteDTO;
import com.example.demo6.models.dto.CuentaDTO;
import com.example.demo6.services.ClienteService;
import com.example.demo6.services.CuentaService;

@Controller
public class CuentaController {

    private static final Logger log = LoggerFactory.getLogger(CuentaController.class);

    @Autowired
    private CuentaService cuentaService;

    @Autowired
    private ClienteService clienteService;

    @GetMapping("/clientes/{idCliente}/cuentas")
    public ModelAndView findAllByCliente(@PathVariable Long idCliente) {

        log.info("CuentaController - findAllByCliente: Mostramos todas las cuentas del cliente: " + idCliente);

        // Obtenemos el cliente
        ClienteDTO clienteDTO = new ClienteDTO();
        clienteDTO.setId(idCliente);
        clienteDTO = clienteService.findById(clienteDTO);

        // Obtenemos la lista de cuentas
        List<CuentaDTO> listaCuentasDTO = cuentaService.findAllByCliente(clienteDTO);

        ModelAndView mav = new ModelAndView("cuentas");
        mav.addObject("clienteDTO", clienteDTO);
        mav.addObject("listaCuentasDTO", listaCuentasDTO);

        return mav;
    }

    @GetMapping("/clientes/{idCliente}/cuentas/add")
    public ModelAndView add(@PathVariable Long idCliente) {
        ClienteDTO clienteDTO = new ClienteDTO();
        clienteDTO.setId(idCliente);
        clienteDTO = clienteService.findById(clienteDTO);
        ModelAndView mav = new ModelAndView("cuentaform");
        mav.addObject("clienteDTO", clienteDTO);
        mav.addObject("cuentaDTO", new CuentaDTO());
        mav.addObject("add", true);
        return mav;
    }

    @PostMapping("/clientes/{idCliente}/cuentas/save")
    public ModelAndView save(@PathVariable("idCliente") Long idCliente,
                             @ModelAttribute("cuentaDTO") CuentaDTO cuentaDTO) {
        ClienteDTO clienteDTO = new ClienteDTO();
        clienteDTO.setId(idCliente);
        cuentaDTO.setClienteDTO(clienteDTO);
        cuentaService.save(cuentaDTO);
        return new ModelAndView("redirect:/clientes/{idCliente}/cuentas");
    }

    @GetMapping("/clientes/{idCliente}/cuentas/update/{idCuenta}")
    public ModelAndView update(@PathVariable("idCliente") Long idCliente,
                               @PathVariable("idCuenta") Long idCuenta) {
        ClienteDTO clienteDTO = new ClienteDTO();
        clienteDTO.setId(idCliente);
        clienteDTO = clienteService.findById(clienteDTO);
        CuentaDTO cuentaDTO = new CuentaDTO();
        cuentaDTO.setId(idCuenta);
        cuentaDTO.setClienteDTO(clienteDTO);
        cuentaDTO = cuentaService.findById(cuentaDTO);
        ModelAndView mav = new ModelAndView("cuentaform");
        mav.addObject("clienteDTO", clienteDTO);
        mav.addObject("cuentaDTO", cuentaDTO);
        mav.addObject("add", false);
        return mav;
    }

    // Borrar una cuenta
    @GetMapping("/clientes/{idCliente}/cuentas/delete/{idCuenta}")
    public ModelAndView delete(@PathVariable("idCliente") Long idCliente,
                               @PathVariable("idCuenta") Long idCuenta) {

        log.info("CuentaController - delete: Usamos el metodo 1 para borrar la cuenta:" + idCuenta);

        // Creamos la cuentaDTO
        CuentaDTO cuentaDTO = new CuentaDTO();
        cuentaDTO.setId(idCuenta);

        // Invocamos al metodo de borrar
        cuentaService.delete(cuentaDTO);

        // Redireccionamos para volver a invocar al metodo que escucha /clientes/{idCliente}/cuentas
        ModelAndView mav = new ModelAndView("redirect:/clientes/{idCliente}/cuentas");

        return mav;
    }
}
