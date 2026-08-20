package com.gocorporate.controller;

import com.gocorporate.domain.Reporte;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import oracle.jdbc.OracleTypes;

@Controller
@RequestMapping("/modulos/reportes")
public class ReportesController {

    private final JdbcTemplate jdbcTemplate;

    public ReportesController(DataSource dataSource) {
        this.jdbcTemplate = new JdbcTemplate(dataSource);
    }

    @GetMapping
    public String reportes(
            @RequestParam(required = false, defaultValue = "VIAJES")
            String tipoReporte,

            @RequestParam(required = false)
            String departamento,

            @RequestParam(required = false)
            String fechaInicio,

            @RequestParam(required = false)
            String fechaFin,

            Model model) {

        
    

        cargarResumen(model);


    

        if ("VIAJES".equalsIgnoreCase(tipoReporte)) {

            cargarReporteViajes(
                    departamento,
                    fechaInicio,
                    fechaFin,
                    model
            );

        }  else if ("PRESUPUESTOS".equalsIgnoreCase(tipoReporte)) {
           cargarPresupuestoDepartamentos(departamento, model);


        }  else if ("SOLICITUDES".equalsIgnoreCase(tipoReporte)) {

             cargarEstadoSolicitudes(departamento, model);

}

        


      

        model.addAttribute(
                "tipoReporte",
                tipoReporte
        );

        model.addAttribute(
                "departamentoSeleccionado",
                departamento
        );

        model.addAttribute(
                "fechaInicio",
                fechaInicio
        );

        model.addAttribute(
                "fechaFin",
                fechaFin
        );

        return "modulos/reportes";
    }


    private void cargarResumen(Model model) {

        SimpleJdbcCall llamada =
                new SimpleJdbcCall(jdbcTemplate)
                        .withCatalogName("PKG_REPORTES")
                        .withProcedureName("SP_RESUMEN_GENERAL")
                        .withoutProcedureColumnMetaDataAccess()
                        .declareParameters(
                                new SqlOutParameter(
                                        "P_VIAJES_REALIZADOS",
                                        Types.NUMERIC
                                ),

                                new SqlOutParameter(
                                        "P_SOLICITUDES_APROBADAS",
                                        Types.NUMERIC
                                ),

                                new SqlOutParameter(
                                        "P_PRESUPUESTO_TOTAL",
                                        Types.NUMERIC
                                ),

                                new SqlOutParameter(
                                        "P_GASTO_REAL",
                                        Types.NUMERIC
                                )
                        );

        Map<String, Object> resultado =
                llamada.execute(new HashMap<>());


        Number viajes =
                (Number) resultado.get(
                        "P_VIAJES_REALIZADOS"
                );

        Number solicitudes =
                (Number) resultado.get(
                        "P_SOLICITUDES_APROBADAS"
                );

        Number presupuesto =
                (Number) resultado.get(
                        "P_PRESUPUESTO_TOTAL"
                );

        Number gasto =
                (Number) resultado.get(
                        "P_GASTO_REAL"
                );


        model.addAttribute(
                "viajesRealizados",
                viajes != null
                        ? viajes.intValue()
                        : 0
        );

        model.addAttribute(
                "solicitudesAprobadas",
                solicitudes != null
                        ? solicitudes.intValue()
                        : 0
        );

        model.addAttribute(
                "presupuestoTotal",
                convertirBigDecimal(presupuesto)
        );

        model.addAttribute(
                "gastoReal",
                convertirBigDecimal(gasto)
        );
    }


    /*
     * ================================================================
     * REPORTE DE VIAJES
     * ================================================================
     */

    private void cargarReporteViajes(
            String departamento,
            String fechaInicio,
            String fechaFin,
            Model model) {

        Date inicio = convertirFecha(fechaInicio);
        Date fin = convertirFecha(fechaFin);


        SimpleJdbcCall llamada =
                new SimpleJdbcCall(jdbcTemplate)
                        .withCatalogName("PKG_REPORTES")
                        .withProcedureName("SP_REPORTE_VIAJES")
                        .withoutProcedureColumnMetaDataAccess()
                        .declareParameters(

                                new SqlParameter(
                                        "P_DEPARTAMENTO",
                                        Types.VARCHAR
                                ),

                                new SqlParameter(
                                        "P_FECHA_INICIO",
                                        Types.DATE
                                ),

                                new SqlParameter(
                                        "P_FECHA_FIN",
                                        Types.DATE
                                ),

                                new SqlOutParameter(
                                        "P_CURSOR",
                                        OracleTypes.CURSOR,
                                        (rs, rowNum) -> {

                                            Reporte reporte =
                                                    new Reporte();

                                            reporte.setEmpleado(
                                                    rs.getString(
                                                            "EMPLEADO"
                                                    )
                                            );

                                            reporte.setDepartamento(
                                                    rs.getString(
                                                            "DEPARTAMENTO"
                                                    )
                                            );

                                            reporte.setDestino(
                                                    rs.getString(
                                                            "DESTINO"
                                                    )
                                            );


                                            Date fecha =
                                                    rs.getDate(
                                                            "FECHA_VIAJE"
                                                    );

                                            if (fecha != null) {

                                                reporte.setFechaViaje(
                                                        fecha.toLocalDate()
                                                );
                                            }


                                            BigDecimal presupuesto =
                                                    rs.getBigDecimal(
                                                            "PRESUPUESTO"
                                                    );

                                            reporte.setPresupuesto(
                                                    presupuesto != null
                                                            ? presupuesto
                                                            : BigDecimal.ZERO
                                            );


                                            BigDecimal gasto =
                                                    rs.getBigDecimal(
                                                            "GASTO_REAL"
                                                    );

                                            reporte.setGastoReal(
                                                    gasto != null
                                                            ? gasto
                                                            : BigDecimal.ZERO
                                            );


                                            reporte.setEstado(
                                                    rs.getString(
                                                            "ESTADO"
                                                    )
                                            );

                                            return reporte;
                                        }
                                )
                        );


        Map<String, Object> parametros =
                new HashMap<>();


        if (departamento == null ||
            departamento.trim().isEmpty()) {

            parametros.put(
                    "P_DEPARTAMENTO",
                    null
            );

        } else {

            parametros.put(
                    "P_DEPARTAMENTO",
                    departamento
            );
        }


        parametros.put(
                "P_FECHA_INICIO",
                inicio
        );

        parametros.put(
                "P_FECHA_FIN",
                fin
        );


        Map<String, Object> resultado =
                llamada.execute(parametros);


        @SuppressWarnings("unchecked")
        List<Reporte> reportes =
                (List<Reporte>)
                resultado.get("P_CURSOR");


        if (reportes == null) {

            reportes =
                    new ArrayList<>();
        }


        model.addAttribute(
                "reportes",
                reportes
        );
    }


  

        private void cargarPresupuestoDepartamentos(
            String departamento,
            Model model) {

        SimpleJdbcCall llamada =
                new SimpleJdbcCall(jdbcTemplate)
                        .withCatalogName("PKG_REPORTES")
                        .withProcedureName(
                                "SP_PRESUPUESTO_POR_DEPARTAMENTO"
                        )
                        .withoutProcedureColumnMetaDataAccess()
                        .declareParameters(

                                new SqlParameter(
                                        "P_DEPARTAMENTO",
                                        Types.VARCHAR
                                ),

                                new SqlOutParameter(
                                        "P_CURSOR",
                                        OracleTypes.CURSOR,
                                        (rs, rowNum) -> {

                                            Map<String, Object> fila =
                                                    new HashMap<>();

                                            fila.put(
                                                    "departamento",
                                                    rs.getString(
                                                            "NOMBRE_DEPARTAMENTO"
                                                    )
                                            );

                                            fila.put(
                                                    "presupuestoTotal",
                                                    rs.getBigDecimal(
                                                            "PRESUPUESTO_TOTAL"
                                                    )
                                            );

                                            fila.put(
                                                    "gastoReal",
                                                    rs.getBigDecimal(
                                                            "GASTO_REAL"
                                                    )
                                            );

                                            fila.put(
                                                    "porcentajeUsado",
                                                    rs.getBigDecimal(
                                                            "PORCENTAJE_USADO"
                                                    )
                                            );

                                            return fila;
                                        }
                                )
                        );

        Map<String, Object> parametros =
                new HashMap<>();

        parametros.put(
                "P_DEPARTAMENTO",
                (departamento == null || departamento.trim().isEmpty())
                        ? null
                        : departamento
        );

        Map<String, Object> resultado =
                llamada.execute(parametros);

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> presupuestos =
                (List<Map<String, Object>>)
                resultado.get("P_CURSOR");

        if (presupuestos == null) {

            presupuestos =
                    new ArrayList<>();
        }

        model.addAttribute(
                "presupuestosDepartamentos",
                presupuestos
        );
    
    }



    private void cargarEstadoSolicitudes(
        String departamento,
        Model model) {

    SimpleJdbcCall llamada =
            new SimpleJdbcCall(jdbcTemplate)
                    .withCatalogName("PKG_REPORTES")
                    .withProcedureName(
                            "SP_ESTADO_SOLICITUDES"
                    )
                    .withoutProcedureColumnMetaDataAccess()
                    .declareParameters(

                            new SqlParameter(
                                    "P_DEPARTAMENTO",
                                    Types.VARCHAR
                            ),

                            new SqlOutParameter(
                                    "P_CURSOR",
                                    OracleTypes.CURSOR,
                                    (rs, rowNum) -> {

                                        Map<String, Object> fila =
                                                new HashMap<>();

                                        fila.put(
                                                "estado",
                                                rs.getString(
                                                        "ESTADO"
                                                )
                                        );

                                        fila.put(
                                                "cantidad",
                                                rs.getInt(
                                                        "CANTIDAD"
                                                )
                                        );

                                        return fila;
                                    }
                            )
                    );


    Map<String, Object> parametros =
            new HashMap<>();

    parametros.put(
            "P_DEPARTAMENTO",
            (departamento == null || departamento.trim().isEmpty())
                    ? null
                    : departamento
    );


    Map<String, Object> resultado =
            llamada.execute(parametros);


    @SuppressWarnings("unchecked")
    List<Map<String, Object>> estados =
            (List<Map<String, Object>>)
            resultado.get("P_CURSOR");


    if (estados == null) {

        estados =
                new ArrayList<>();
    }


    model.addAttribute(
            "estadosSolicitudes",
            estados
    );
}


    private Date convertirFecha(String fecha) {

        if (fecha == null ||
            fecha.trim().isEmpty()) {

            return null;
        }

        try {

            LocalDate localDate =
                    LocalDate.parse(fecha);

            return Date.valueOf(localDate);

        } catch (Exception e) {

            return null;
        }
    }




    private BigDecimal convertirBigDecimal(
            Number numero) {

        if (numero == null) {

            return BigDecimal.ZERO;
        }

        if (numero instanceof BigDecimal) {

            return (BigDecimal) numero;
        }

        return BigDecimal.valueOf(
                numero.doubleValue()
        );
    }
}