package com.gocorporate.controller;

import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class NotificacionesController {

    private final JdbcTemplate jdbcTemplate;

    public NotificacionesController(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @GetMapping("/modulos/notificaciones")
    public String notificaciones(
            Authentication authentication,
            Model model) {

        Map<String, Object> usuario =
                obtenerDatosUsuario(authentication);

        Number idEmpleado =
                (Number) usuario.get("ID_EMPLEADO");

        List<Map<String, Object>> notificaciones =
                listarNotificaciones(idEmpleado.longValue());

        Map<String, Object> resumen =
                obtenerResumen(idEmpleado.longValue());

        model.addAttribute(
                "notificaciones",
                notificaciones
        );

        model.addAttribute(
                "noLeidas",
                resumen.get("NO_LEIDAS")
        );

        model.addAttribute(
                "leidas",
                resumen.get("LEIDAS")
        );

        model.addAttribute(
                "total",
                resumen.get("TOTAL")
        );

        return "modulos/notificaciones";
    }

    @PostMapping("/modulos/notificaciones/marcar")
    public String marcarLeida(
            @RequestParam("id") Long id,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        Map<String, Object> usuario =
                obtenerDatosUsuario(authentication);

        Number idEmpleado =
                (Number) usuario.get("ID_EMPLEADO");

        SimpleJdbcCall call =
                new SimpleJdbcCall(jdbcTemplate)
                        .withProcedureName("PKG_NOTIFICACIONES.MARCAR_LEIDA")
                        .withoutProcedureColumnMetaDataAccess()
                        .declareParameters(
                                new SqlParameter(
                                        "P_ID_NOTIFICACION",
                                        Types.NUMERIC
                                ),
                                new SqlParameter(
                                        "P_ID_EMPLEADO",
                                        Types.NUMERIC
                                )
                        );

        call.execute(
                Map.of(
                        "P_ID_NOTIFICACION", id,
                        "P_ID_EMPLEADO", idEmpleado.longValue()
                )
        );

        redirectAttributes.addFlashAttribute(
                "mensaje",
                "Notificación marcada como leída."
        );

        return "redirect:/modulos/notificaciones";
    }

    @PostMapping("/modulos/notificaciones/marcar-todas")
    public String marcarTodas(
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        Map<String, Object> usuario =
                obtenerDatosUsuario(authentication);

        Number idEmpleado =
                (Number) usuario.get("ID_EMPLEADO");

        SimpleJdbcCall call =
                new SimpleJdbcCall(jdbcTemplate)
                        .withProcedureName(
                                "PKG_NOTIFICACIONES.MARCAR_TODAS_LEIDAS"
                        )
                        .withoutProcedureColumnMetaDataAccess()
                        .declareParameters(
                                new SqlParameter(
                                        "P_ID_EMPLEADO",
                                        Types.NUMERIC
                                )
                        );

        call.execute(
                Map.of(
                        "P_ID_EMPLEADO",
                        idEmpleado.longValue()
                )
        );

        redirectAttributes.addFlashAttribute(
                "mensaje",
                "Todas las notificaciones fueron marcadas como leídas."
        );

        return "redirect:/modulos/notificaciones";
    }

    private List<Map<String, Object>> listarNotificaciones(
            Long idEmpleado) {

        SimpleJdbcCall call =
                new SimpleJdbcCall(jdbcTemplate)
                        .withProcedureName(
                                "PKG_NOTIFICACIONES.LISTAR_NOTIFICACIONES"
                        )
                        .withoutProcedureColumnMetaDataAccess()
                        .declareParameters(
                                new SqlParameter(
                                        "P_ID_EMPLEADO",
                                        Types.NUMERIC
                                ),
                                new SqlOutParameter(
                                        "P_RESULTADO",
                                        Types.REF_CURSOR
                                )
                        );

        Map<String, Object> resultado =
                call.execute(
                        Map.of(
                                "P_ID_EMPLEADO",
                                idEmpleado
                        )
                );

        Object datos =
                resultado.get("P_RESULTADO");

        if (datos instanceof List<?>) {
            return (List<Map<String, Object>>) datos;
        }

        return new ArrayList<>();
    }

    private Map<String, Object> obtenerResumen(
            Long idEmpleado) {

        SimpleJdbcCall call =
                new SimpleJdbcCall(jdbcTemplate)
                        .withProcedureName(
                                "PKG_NOTIFICACIONES.RESUMEN_NOTIFICACIONES"
                        )
                        .withoutProcedureColumnMetaDataAccess()
                        .declareParameters(
                                new SqlParameter(
                                        "P_ID_EMPLEADO",
                                        Types.NUMERIC
                                ),
                                new SqlOutParameter(
                                        "P_NO_LEIDAS",
                                        Types.NUMERIC
                                ),
                                new SqlOutParameter(
                                        "P_LEIDAS",
                                        Types.NUMERIC
                                ),
                                new SqlOutParameter(
                                        "P_TOTAL",
                                        Types.NUMERIC
                                )
                        );

        return call.execute(
                Map.of(
                        "P_ID_EMPLEADO",
                        idEmpleado
                )
        );
    }

    private Map<String, Object> obtenerDatosUsuario(
            Authentication authentication) {

        @SuppressWarnings("unchecked")
        Map<String, Object> datos =
                (Map<String, Object>)
                authentication.getDetails();

        return datos;
    }
}