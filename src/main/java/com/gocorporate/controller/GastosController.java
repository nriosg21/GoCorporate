package com.gocorporate.controller;

import java.sql.Types;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.security.core.Authentication;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/modulos")
public class GastosController {

    private final JdbcTemplate jdbcTemplate;

    public GastosController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/gastos")
    public String gastos(
            @RequestParam(value = "idGasto", required = false) Integer idGasto,
            Authentication authentication,
            Model model) {

        @SuppressWarnings("unchecked")
        Map<String, Object> usuarioBD
                = (Map<String, Object>) authentication.getDetails();

        Number idEmpleado
                = (Number) usuarioBD.get("ID_EMPLEADO");

        SimpleJdbcCall listarGastos
                = new SimpleJdbcCall(jdbcTemplate)
                        .withCatalogName("PKG_GASTOS")
                        .withProcedureName("LISTAR_GASTOS")
                        .declareParameters(
                                new SqlParameter(
                                        "P_ID_EMPLEADO",
                                        Types.NUMERIC
                                ),
                                new SqlOutParameter(
                                        "P_RESULTADO",
                                        Types.REF_CURSOR
                                )
                        )
                        .returningResultSet(
                                "P_RESULTADO",
                                (rs, rowNum) -> {

                                    Map<String, Object> gasto
                                    = new HashMap<>();

                                    gasto.put(
                                            "ID_GASTO",
                                            rs.getObject("ID_GASTO")
                                    );

                                    gasto.put(
                                            "ID_VIAJE",
                                            rs.getObject("ID_VIAJE")
                                    );

                                    gasto.put(
                                            "CATEGORIA",
                                            rs.getObject("CATEGORIA")
                                    );

                                    gasto.put(
                                            "DESCRIPCION",
                                            rs.getObject("DESCRIPCION")
                                    );

                                    gasto.put(
                                            "MONTO",
                                            rs.getObject("MONTO")
                                    );

                                    gasto.put(
                                            "FECHA_GASTO",
                                            rs.getObject("FECHA_GASTO")
                                    );

                                    gasto.put(
                                            "COMPROBANTE",
                                            rs.getObject("COMPROBANTE")
                                    );

                                    return gasto;
                                }
                        );

        Map<String, Object> parametrosGastos
                = new HashMap<>();

        parametrosGastos.put(
                "P_ID_EMPLEADO",
                idEmpleado
        );

        Map<String, Object> resultadoGastos
                = listarGastos.execute(parametrosGastos);

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> gastos
                = (List<Map<String, Object>>) resultadoGastos.get("P_RESULTADO");

        model.addAttribute(
                "gastos",
                gastos
        );

        if (idGasto != null && gastos != null) {

            for (Map<String, Object> gasto : gastos) {

                Object id
                        = gasto.get("ID_GASTO");

                if (id != null
                        && Integer.valueOf(id.toString())
                                .equals(idGasto)) {

                    model.addAttribute(
                            "editarGasto",
                            gasto
                    );

                    break;
                }
            }
        }

        SimpleJdbcCall resumenGastos
                = new SimpleJdbcCall(jdbcTemplate)
                        .withCatalogName("PKG_GASTOS")
                        .withProcedureName("RESUMEN_GASTOS")
                        .declareParameters(
                                new SqlParameter(
                                        "P_ID_EMPLEADO",
                                        Types.NUMERIC
                                ),
                                new SqlOutParameter(
                                        "P_TOTAL_REGISTRADO",
                                        Types.NUMERIC
                                ),
                                new SqlOutParameter(
                                        "P_GASTOS_REGISTRADOS",
                                        Types.NUMERIC
                                ),
                                new SqlOutParameter(
                                        "P_COMPROBANTES_PENDIENTES",
                                        Types.NUMERIC
                                )
                        );

        Map<String, Object> parametrosResumen
                = new HashMap<>();

        parametrosResumen.put(
                "P_ID_EMPLEADO",
                idEmpleado
        );

        Map<String, Object> resultadoResumen
                = resumenGastos.execute(parametrosResumen);

        model.addAttribute(
                "totalRegistrado",
                resultadoResumen.get(
                        "P_TOTAL_REGISTRADO"
                )
        );

        model.addAttribute(
                "gastosRegistrados",
                resultadoResumen.get(
                        "P_GASTOS_REGISTRADOS"
                )
        );

        model.addAttribute(
                "comprobantesPendientes",
                resultadoResumen.get(
                        "P_COMPROBANTES_PENDIENTES"
                )
        );

        List<Map<String, Object>> viajes
                = jdbcTemplate.queryForList(
                        "SELECT V.ID_VIAJE, SV.DESTINO "
                        + "FROM VIAJE V "
                        + "INNER JOIN SOLICITUD_VIAJE SV "
                        + "ON SV.ID_SOLICITUD = V.ID_SOLICITUD "
                        + "WHERE SV.ID_EMPLEADO = ? "
                        + "ORDER BY V.ID_VIAJE",
                        idEmpleado
                );

        model.addAttribute(
                "viajes",
                viajes
        );

        return "modulos/gastos";
    }

    @PostMapping("/gastos")
    public String registrarGasto(
            @RequestParam("idViaje") Integer idViaje,
            @RequestParam("categoria") String categoria,
            @RequestParam("descripcion") String descripcion,
            @RequestParam("monto") Double monto,
            @RequestParam("fechaGasto") String fechaGasto,
            @RequestParam(value = "comprobante", required = false) MultipartFile comprobante) {

        String nombreComprobante = null;

        if (comprobante != null && !comprobante.isEmpty()) {
            nombreComprobante = comprobante.getOriginalFilename();
        }

        SimpleJdbcCall registrarGasto
                = new SimpleJdbcCall(jdbcTemplate)
                        .withCatalogName("PKG_GASTOS")
                        .withProcedureName("REGISTRAR_GASTO")
                        .declareParameters(
                                new SqlParameter(
                                        "P_ID_VIAJE",
                                        Types.NUMERIC
                                ),
                                new SqlParameter(
                                        "P_CATEGORIA",
                                        Types.VARCHAR
                                ),
                                new SqlParameter(
                                        "P_DESCRIPCION",
                                        Types.VARCHAR
                                ),
                                new SqlParameter(
                                        "P_MONTO",
                                        Types.NUMERIC
                                ),
                                new SqlParameter(
                                        "P_FECHA_GASTO",
                                        Types.DATE
                                ),
                                new SqlParameter(
                                        "P_COMPROBANTE",
                                        Types.VARCHAR
                                )
                        );

        Map<String, Object> parametros
                = new HashMap<>();

        parametros.put(
                "P_ID_VIAJE",
                idViaje
        );

        parametros.put(
                "P_CATEGORIA",
                categoria
        );

        parametros.put(
                "P_DESCRIPCION",
                descripcion
        );

        parametros.put(
                "P_MONTO",
                monto
        );

        parametros.put(
                "P_FECHA_GASTO",
                java.sql.Date.valueOf(fechaGasto)
        );

        parametros.put(
                "P_COMPROBANTE",
                nombreComprobante
        );

        registrarGasto.execute(parametros);

        return "redirect:/modulos/gastos";
    }

    @PostMapping("/gastos/editar")
    public String editarGasto(
            @RequestParam("idGasto") Integer idGasto,
            @RequestParam("idViaje") Integer idViaje,
            @RequestParam("categoria") String categoria,
            @RequestParam("descripcion") String descripcion,
            @RequestParam("monto") Double monto,
            @RequestParam("fechaGasto") String fechaGasto,
            @RequestParam(value = "comprobante", required = false) MultipartFile comprobante) {

        String nombreComprobante = null;

        if (comprobante != null && !comprobante.isEmpty()) {
            nombreComprobante = comprobante.getOriginalFilename();
        }

        SimpleJdbcCall editarGasto
                = new SimpleJdbcCall(jdbcTemplate)
                        .withCatalogName("PKG_GASTOS")
                        .withProcedureName("EDITAR_GASTO")
                        .declareParameters(
                                new SqlParameter(
                                        "P_ID_GASTO",
                                        Types.NUMERIC
                                ),
                                new SqlParameter(
                                        "P_ID_VIAJE",
                                        Types.NUMERIC
                                ),
                                new SqlParameter(
                                        "P_CATEGORIA",
                                        Types.VARCHAR
                                ),
                                new SqlParameter(
                                        "P_DESCRIPCION",
                                        Types.VARCHAR
                                ),
                                new SqlParameter(
                                        "P_MONTO",
                                        Types.NUMERIC
                                ),
                                new SqlParameter(
                                        "P_FECHA_GASTO",
                                        Types.DATE
                                ),
                                new SqlParameter(
                                        "P_COMPROBANTE",
                                        Types.VARCHAR
                                )
                        );

        Map<String, Object> parametros
                = new HashMap<>();

        parametros.put(
                "P_ID_GASTO",
                idGasto
        );

        parametros.put(
                "P_ID_VIAJE",
                idViaje
        );

        parametros.put(
                "P_CATEGORIA",
                categoria
        );

        parametros.put(
                "P_DESCRIPCION",
                descripcion
        );

        parametros.put(
                "P_MONTO",
                monto
        );

        parametros.put(
                "P_FECHA_GASTO",
                java.sql.Date.valueOf(fechaGasto)
        );

        parametros.put(
                "P_COMPROBANTE",
                nombreComprobante
        );

        editarGasto.execute(parametros);

        return "redirect:/modulos/gastos";
    }

    @PostMapping("/gastos/eliminar")
    public String eliminarGasto(
            @RequestParam("idGasto") Integer idGasto) {

        SimpleJdbcCall eliminarGasto
                = new SimpleJdbcCall(jdbcTemplate)
                        .withCatalogName("PKG_GASTOS")
                        .withProcedureName("ELIMINAR_GASTO")
                        .declareParameters(
                                new SqlParameter(
                                        "P_ID_GASTO",
                                        Types.NUMERIC
                                )
                        );

        Map<String, Object> parametros
                = new HashMap<>();

        parametros.put(
                "P_ID_GASTO",
                idGasto
        );

        eliminarGasto.execute(parametros);

        return "redirect:/modulos/gastos";
    }
}
