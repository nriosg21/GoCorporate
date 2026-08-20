package com.gocorporate.controller;


import java.sql.SQLException;
import java.sql.Types;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/modulos")
public class SolicitudesController {

    private final JdbcTemplate jdbcTemplate;

    public SolicitudesController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/solicitudes")
    public String solicitudes(
            @RequestParam(value = "idSolicitud", required = false) Integer idSolicitud,
            Model model) {

        SimpleJdbcCall listarSolicitudes =
                new SimpleJdbcCall(jdbcTemplate)
                        .withCatalogName("PKG_SOLICITUDES")
                        .withProcedureName("SP_LISTAR_TODAS")
                        .declareParameters(
                                new SqlOutParameter(
                                        "P_CURSOR",
                                        Types.REF_CURSOR
                                )
                        )
                        .returningResultSet(
                                "P_CURSOR",
                                (rs, rowNum) -> {
                                    Map<String, Object> solicitud =
                                            new HashMap<>();

                                    solicitud.put(
                                            "ID_SOLICITUD",
                                            rs.getObject("ID_SOLICITUD")
                                    );

                                    solicitud.put(
                                            "NOMBRE_EMPLEADO",
                                            rs.getObject("NOMBRE_EMPLEADO")
                                    );

                                    solicitud.put(
                                            "DESTINO",
                                            rs.getObject("DESTINO")
                                    );

                                    solicitud.put(
                                            "FECHA_SALIDA",
                                            rs.getObject("FECHA_SALIDA")
                                    );

                                    solicitud.put(
                                            "FECHA_REGRESO",
                                            rs.getObject("FECHA_REGRESO")
                                    );

                                    solicitud.put(
                                            "MOTIVO",
                                            rs.getObject("MOTIVO")
                                    );

                                    solicitud.put(
                                            "PRESUPUESTO_ESTIMADO",
                                            rs.getObject("PRESUPUESTO_ESTIMADO")
                                    );

                                    solicitud.put(
                                            "ESTADO",
                                            rs.getObject("ESTADO")
                                    );

                                    solicitud.put(
                                            "TIPO_VIAJE",
                                            rs.getObject("TIPO_VIAJE")
                                    );

                                    return solicitud;
                                }
                        );

        Map<String, Object> resultado =
                listarSolicitudes.execute();

        List<Map<String, Object>> solicitudes =
                (List<Map<String, Object>>)
                        resultado.get("P_CURSOR");

        model.addAttribute(
                "solicitudes",
                solicitudes
        );

        SimpleJdbcCall listarEmpleados =
                new SimpleJdbcCall(jdbcTemplate)
                        .withCatalogName("PKG_SOLICITUDES")
                        .withProcedureName("SP_LISTAR_EMPLEADOS")
                        .declareParameters(
                                new SqlOutParameter(
                                        "P_CURSOR",
                                        Types.REF_CURSOR
                                )
                        )
                        .returningResultSet(
                                "P_CURSOR",
                                (rs, rowNum) -> {
                                    Map<String, Object> empleado =
                                            new HashMap<>();

                                    empleado.put(
                                            "ID_EMPLEADO",
                                            rs.getObject("ID_EMPLEADO")
                                    );

                                    empleado.put(
                                            "NOMBRE",
                                            rs.getObject("NOMBRE")
                                    );

                                    return empleado;
                                }
                        );

        Map<String, Object> resultadoEmpleados =
                listarEmpleados.execute();

        List<Map<String, Object>> empleados =
                (List<Map<String, Object>>)
                        resultadoEmpleados.get("P_CURSOR");

        model.addAttribute(
                "empleados",
                empleados
        );

        if (idSolicitud != null && solicitudes != null) {

            for (Map<String, Object> solicitud : solicitudes) {

                Number id =
                        (Number) solicitud.get("ID_SOLICITUD");

                if (id != null &&
                    id.intValue() == idSolicitud) {

                    model.addAttribute(
                            "editarSolicitud",
                            solicitud
                    );

                    break;
                }
            }
        }

        return "modulos/solicitudes";
    }

    @PostMapping("/solicitudes/registrar")
    public String registrarSolicitud(
            @RequestParam("idEmpleado") Integer idEmpleado,
            @RequestParam("destino") String destino,
            @RequestParam("fechaSalida") String fechaSalida,
            @RequestParam("fechaRegreso") String fechaRegreso,
            @RequestParam("motivo") String motivo,
            @RequestParam("presupuesto") Double presupuesto,
            @RequestParam("tipoViaje") String tipoViaje,
            @RequestParam(value = "observaciones", required = false) String observaciones,
            RedirectAttributes redirectAttributes) {

        try {
            SimpleJdbcCall call =
                    new SimpleJdbcCall(jdbcTemplate)
                            .withCatalogName("PKG_SOLICITUDES")
                            .withProcedureName("SP_CREAR_SOLICITUD")
                            .withoutProcedureColumnMetaDataAccess()
                            .declareParameters(
                                    new SqlParameter(
                                            "P_ID_EMPLEADO",
                                            Types.NUMERIC
                                    ),
                                    new SqlParameter(
                                            "P_DESTINO",
                                            Types.VARCHAR
                                    ),
                                    new SqlParameter(
                                            "P_FECHA_SALIDA",
                                            Types.DATE
                                    ),
                                    new SqlParameter(
                                            "P_FECHA_REGRESO",
                                            Types.DATE
                                    ),
                                    new SqlParameter(
                                            "P_MOTIVO",
                                            Types.VARCHAR
                                    ),
                                    new SqlParameter(
                                            "P_PRESUPUESTO",
                                            Types.NUMERIC
                                    ),
                                    new SqlParameter(
                                            "P_TIPO_VIAJE",
                                            Types.VARCHAR
                                    ),
                                    new SqlParameter(
                                            "P_OBSERVACIONES",
                                            Types.VARCHAR
                                    )
                            );

            call.execute(
                    Map.of(
                            "P_ID_EMPLEADO", idEmpleado,
                            "P_DESTINO", destino,
                            "P_FECHA_SALIDA", java.sql.Date.valueOf(fechaSalida),
                            "P_FECHA_REGRESO", java.sql.Date.valueOf(fechaRegreso),
                            "P_MOTIVO", motivo,
                            "P_PRESUPUESTO", presupuesto,
                            "P_TIPO_VIAJE", tipoViaje,
                            "P_OBSERVACIONES",
                            observaciones == null ? "" : observaciones
                    )
            );

            redirectAttributes.addFlashAttribute(
                    "mensaje",
                    "Solicitud registrada correctamente."
            );
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", mensajeAmigable(e));
        }

        return "redirect:/modulos/solicitudes";
    }

    @PostMapping("/solicitudes/actualizar")
    public String actualizarSolicitud(
            @RequestParam("idSolicitud") Integer idSolicitud,
            @RequestParam("destino") String destino,
            @RequestParam("fechaSalida") String fechaSalida,
            @RequestParam("fechaRegreso") String fechaRegreso,
            @RequestParam("motivo") String motivo,
            @RequestParam("presupuesto") Double presupuesto,
            RedirectAttributes redirectAttributes) {

        try {
            SimpleJdbcCall call =
                    new SimpleJdbcCall(jdbcTemplate)
                            .withCatalogName("PKG_SOLICITUDES")
                            .withProcedureName("SP_ACTUALIZAR_SOLICITUD")
                            .withoutProcedureColumnMetaDataAccess()
                            .declareParameters(
                                    new SqlParameter(
                                            "P_ID_SOLICITUD",
                                            Types.NUMERIC
                                    ),
                                    new SqlParameter(
                                            "P_DESTINO",
                                            Types.VARCHAR
                                    ),
                                    new SqlParameter(
                                            "P_FECHA_SALIDA",
                                            Types.DATE
                                    ),
                                    new SqlParameter(
                                            "P_FECHA_REGRESO",
                                            Types.DATE
                                    ),
                                    new SqlParameter(
                                            "P_MOTIVO",
                                            Types.VARCHAR
                                    ),
                                    new SqlParameter(
                                            "P_PRESUPUESTO",
                                            Types.NUMERIC
                                    )
                            );

            call.execute(
                    Map.of(
                            "P_ID_SOLICITUD", idSolicitud,
                            "P_DESTINO", destino,
                            "P_FECHA_SALIDA", java.sql.Date.valueOf(fechaSalida),
                            "P_FECHA_REGRESO", java.sql.Date.valueOf(fechaRegreso),
                            "P_MOTIVO", motivo,
                            "P_PRESUPUESTO", presupuesto
                    )
            );

            redirectAttributes.addFlashAttribute(
                    "mensaje",
                    "Solicitud actualizada correctamente."
            );
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", mensajeAmigable(e));
        }

        return "redirect:/modulos/solicitudes";
    }

    @PostMapping("/solicitudes/eliminar")
    public String eliminarSolicitud(
            @RequestParam("idSolicitud") Integer idSolicitud,
            RedirectAttributes redirectAttributes) {

        try {
            SimpleJdbcCall call =
                    new SimpleJdbcCall(jdbcTemplate)
                            .withCatalogName("PKG_SOLICITUDES")
                            .withProcedureName("SP_ELIMINAR_SOLICITUD")
                            .withoutProcedureColumnMetaDataAccess()
                            .declareParameters(
                                    new SqlParameter(
                                            "P_ID_SOLICITUD",
                                            Types.NUMERIC
                                    )
                            );

            call.execute(
                    Map.of(
                            "P_ID_SOLICITUD",
                            idSolicitud
                    )
            );

            redirectAttributes.addFlashAttribute(
                    "mensaje",
                    "Solicitud eliminada correctamente."
            );
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", mensajeAmigable(e));
        }

        return "redirect:/modulos/solicitudes";
    }

    private String mensajeAmigable(Exception e) {
        Throwable causa = e;
        while (causa != null) {
            if (causa instanceof SQLException) {
                String msg = causa.getMessage();
                if (msg != null && !msg.isBlank()) {
                    String primeraLinea = msg.split("\n")[0].trim();
                    return primeraLinea.replaceFirst("^ORA-\\d+:\\s*", "");
                }
            }
            causa = causa.getCause();
        }
        return "No se pudo completar la operación. Verifique los datos ingresados.";
    }
}
