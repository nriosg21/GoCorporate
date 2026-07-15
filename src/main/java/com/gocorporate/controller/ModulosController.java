package com.gocorporate.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/modulos")
public class ModulosController {

    @GetMapping("/solicitudes")
    public String solicitudes() {
        return "modulos/solicitudes";
    }

    @GetMapping("/aprobaciones")
    public String aprobaciones() {
        return "modulos/aprobaciones";
    }

    @GetMapping("/reservas")
    public String reservas() {
        return "modulos/reservas";
    }

    @GetMapping("/gastos")
    public String gastos() {
        return "modulos/gastos";
    }

    @GetMapping("/notificaciones")
    public String notificaciones() {
        return "modulos/notificaciones";
    }

    @GetMapping("/reportes")
    public String reportes() {
        return "modulos/reportes";
    }
}