package com.gocorporate.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/administrador")
public class AdministradorController {

    @GetMapping("/inicio")
    public String inicioAdministrador() {
        return "administrador/inicio";
    }

    @GetMapping("/empleados")
    public String empleados() {
        return "administrador/empleados";
    }

    @GetMapping("/usuarios")
    public String usuarios() {
        return "administrador/usuarios";
    }

    @GetMapping("/departamentos")
    public String departamentos() {
        return "administrador/departamentos";
    }

    @GetMapping("/roles")
    public String roles() {
        return "administrador/roles";
    }

    @GetMapping("/solicitudes")
    public String solicitudes() {
        return "administrador/solicitudes";
    }

    @GetMapping("/viajes")
    public String viajes() {
        return "administrador/viajes";
    }

    @GetMapping("/reservas")
    public String reservas() {
        return "administrador/reservas";
    }

    @GetMapping("/reportes")
    public String reportes() {
        return "administrador/reportes";
    }
}