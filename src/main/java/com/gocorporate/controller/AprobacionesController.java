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
public class AprobacionesController {

    private final JdbcTemplate jdbcTemplate;

    public AprobacionesController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/aprobaciones")
    public String aprobaciones(
            @RequestParam(value = "idSolicitud", required = false) Integer idSolicitud,
            Model model) {

        SimpleJdbcCall listarPendientes =
                new SimpleJdbcCall(jdbcTemplate)
                        .withCatalogName("PKG_APROBACIONES")
                        .withProcedureName("SP_LISTAR_PENDIENTES")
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
                                            "PRESUPUESTO_ESTIMADO",
                                            rs.getObject("PRESUPUESTO_ESTIMADO")
                                    );

                                    solicitud.put(
                                            "ESTADO",
                                            rs.getObject("ESTADO")
                                    );

                                    return solicitud;
                                }
                        );

        Map<String, Object> resultado =
                listarPendientes.execute();

        List<Map<String, Object>> solicitudes =
                (List<Map<String, Object>>)
                        resultado.get("P_CURSOR");

        model.addAttribute(
                "solicitudes",
                solicitudes
        );

        SimpleJdbcCall listarUsuarios =
                new SimpleJdbcCall(jdbcTemplate)
                        .withCatalogName("PKG_APROBACIONES")
                        .withProcedureName("SP_LISTAR_USUARIOS")
                        .declareParameters(
                                new SqlOutParameter(
                                        "P_CURSOR",
                                        Types.REF_CURSOR
                                )
                        )
                        .returningResultSet(
                                "P_CURSOR",
                                (rs, rowNum) -> {

                                    Map<String, Object> usuario =
                                            new HashMap<>();

                                    usuario.put(
                                            "ID_USUARIO",
                                            rs.getObject("ID_USUARIO")
                                    );

                                    usuario.put(
                                            "USUARIO",
                                            rs.getObject("USUARIO")
                                    );

                                    return usuario;
                                }
                        );

        Map<String, Object> resultadoUsuarios =
                listarUsuarios.execute();

        List<Map<String, Object>> usuarios =
                (List<Map<String, Object>>)
                        resultadoUsuarios.get("P_CURSOR");

        model.addAttribute(
                "usuarios",
                usuarios
        );

        if (idSolicitud != null) {

            SimpleJdbcCall obtenerSolicitud =
                    new SimpleJdbcCall(jdbcTemplate)
                            .withCatalogName("PKG_APROBACIONES")
                            .withProcedureName("SP_OBTENER_SOLICITUD")
                            .declareParameters(
                                    new SqlParameter(
                                            "P_ID_SOLICITUD",
                                            Types.NUMERIC
                                    ),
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
                                                "PRESUPUESTO_ESTIMADO",
                                                rs.getObject("PRESUPUESTO_ESTIMADO")
                                        );

                                        solicitud.put(
                                                "MOTIVO",
                                                rs.getObject("MOTIVO")
                                        );

                                        solicitud.put(
                                                "ESTADO",
                                                rs.getObject("ESTADO")
                                        );

                                        return solicitud;
                                    }
                            );

            Map<String, Object> resultadoSolicitud =
                    obtenerSolicitud.execute(
                            Map.of(
                                    "P_ID_SOLICITUD",
                                    idSolicitud
                            )
                    );

            List<Map<String, Object>> datos =
                    (List<Map<String, Object>>)
                            resultadoSolicitud.get("P_CURSOR");

            if (datos != null && !datos.isEmpty()) {

                model.addAttribute(
                        "solicitud",
                        datos.get(0)
                );
            }
        }

        return "modulos/aprobaciones";
    }

    @PostMapping("/aprobaciones/decidir")
    public String decidirSolicitud(
            @RequestParam("idSolicitud") Integer idSolicitud,
            @RequestParam("idUsuarioAprobador") Integer idUsuarioAprobador,
            @RequestParam("decision") String decision,
            @RequestParam(value = "comentario", required = false) String comentario,
            RedirectAttributes redirectAttributes) {

        try {
            SimpleJdbcCall call =
                    new SimpleJdbcCall(jdbcTemplate)
                            .withCatalogName("PKG_APROBACIONES")
                            .withProcedureName("SP_DECIDIR_SOLICITUD")
                            .withoutProcedureColumnMetaDataAccess()
                            .declareParameters(
                                    new SqlParameter(
                                            "P_ID_SOLICITUD",
                                            Types.NUMERIC
                                    ),
                                    new SqlParameter(
                                            "P_ID_USUARIO_APROBADOR",
                                            Types.NUMERIC
                                    ),
                                    new SqlParameter(
                                            "P_DECISION",
                                            Types.VARCHAR
                                    ),
                                    new SqlParameter(
                                            "P_COMENTARIO",
                                            Types.VARCHAR
                                    )
                            );

            call.execute(
                    Map.of(
                            "P_ID_SOLICITUD",
                            idSolicitud,
                            "P_ID_USUARIO_APROBADOR",
                            idUsuarioAprobador,
                            "P_DECISION",
                            decision,
                            "P_COMENTARIO",
                            comentario == null ? "" : comentario
                    )
            );

            redirectAttributes.addFlashAttribute(
                    "mensaje",
                    "Solicitud procesada correctamente."
            );
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("mensajeError", mensajeAmigable(e));
        }

        return "redirect:/modulos/aprobaciones";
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