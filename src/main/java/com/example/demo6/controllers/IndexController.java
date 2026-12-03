package com.example.demo6.controllers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller

public class IndexController {

    @Value("${aplicacion.nombre}")
    private String nombreAplicacion;

    @Value("${asignatura}")
    private String nombreAsignatura;

    @GetMapping("/")
    public ModelAndView index(){
        ModelAndView mav = new ModelAndView("index");
        mav.addObject("titulo", nombreAplicacion);
        mav.addObject("nombreAsignatura", nombreAsignatura);

        return mav;
    }

}













