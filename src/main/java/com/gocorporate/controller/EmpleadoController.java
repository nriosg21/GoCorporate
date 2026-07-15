package com.gocorporate.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/empleado")
public class EmpleadoController {

    @GetMapping("/inicio")
    public String inicioEmpleado() {
        return "empleado/inicio";
    }

    @GetMapping("/solicitudes")
    public String solicitudes() {
        return "empleado/solicitudes";
    }

    @GetMapping("/viajes")
    public String viajes() {
        return "empleado/viajes";
    }

    @GetMapping("/gastos")
    public String gastos() {
        return "empleado/gastos";
    }

    @GetMapping("/notificaciones")
    public String notificaciones() {
        return "empleado/notificaciones";
    }

    @GetMapping("/perfil")
    public String perfil() {
        return "empleado/perfil";
    }
}