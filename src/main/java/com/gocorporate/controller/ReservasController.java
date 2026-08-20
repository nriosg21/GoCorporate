package com.gocorporate.controller;

import java.sql.Date;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/modulos")
public class ReservasController {

    private final JdbcTemplate jdbcTemplate;

    public ReservasController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/reservas")
    public String reservas(
            @RequestParam(value = "idReserva", required = false) Integer idReserva,
            Authentication authentication,
            Model model) {

        @SuppressWarnings("unchecked")
        Map<String, Object> usuarioBD
                = (Map<String, Object>) authentication.getDetails();

        Number idEmpleado
                = (Number) usuarioBD.get("ID_EMPLEADO");

        /*
         * ============================================================
         * LISTAR RESERVAS DEL EMPLEADO
         * ============================================================
         */
        SimpleJdbcCall listarReservas
                = new SimpleJdbcCall(jdbcTemplate)
                        .withCatalogName("PKG_RESERVAS")
                        .withProcedureName("SP_LISTAR_RESERVAS_COMPLETO")
                        .declareParameters(
                                new SqlParameter(
                                        "P_ID_EMPLEADO",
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

                                    Map<String, Object> reserva
                                    = new HashMap<>();

                                    reserva.put(
                                            "ID_RESERVA",
                                            rs.getObject("ID_RESERVA")
                                    );

                                    reserva.put(
                                            "ID_VIAJE",
                                            rs.getObject("ID_VIAJE")
                                    );

                                    reserva.put(
                                            "DESTINO",
                                            rs.getObject("DESTINO")
                                    );

                                    reserva.put(
                                            "TIPO_RESERVA",
                                            rs.getObject("TIPO_RESERVA")
                                    );

                                    reserva.put(
                                            "COSTO",
                                            rs.getObject("COSTO")
                                    );

                                    reserva.put(
                                            "ESTADO_RESERVA",
                                            rs.getObject("ESTADO_RESERVA")
                                    );

                                    reserva.put(
                                            "PROVEEDOR",
                                            rs.getObject("PROVEEDOR")
                                    );

                                    reserva.put(
                                            "CODIGO_RESERVA",
                                            rs.getObject("CODIGO_RESERVA")
                                    );

                                    reserva.put(
                                            "DETALLE",
                                            rs.getObject("DETALLE")
                                    );

                                    return reserva;
                                }
                        );

        Map<String, Object> parametrosReservas
                = new HashMap<>();

        parametrosReservas.put(
                "P_ID_EMPLEADO",
                idEmpleado
        );

        Map<String, Object> resultadoReservas
                = listarReservas.execute(parametrosReservas);

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> reservas
                = (List<Map<String, Object>>) resultadoReservas.get("P_CURSOR");

        model.addAttribute(
                "reservas",
                reservas
        );

        /*
         * ============================================================
         * RESERVA SELECCIONADA PARA EDITAR
         * ============================================================
         */
        if (idReserva != null && reservas != null) {

            for (Map<String, Object> reserva : reservas) {

                Object id
                        = reserva.get("ID_RESERVA");

                if (id != null
                        && Integer.parseInt(id.toString()) == idReserva) {

                    model.addAttribute(
                            "editarReserva",
                            reserva
                    );

                    break;
                }
            }
        }

        /*
         * ============================================================
         * LISTAR VIAJES APROBADOS DEL EMPLEADO
         * ============================================================
         */
        SimpleJdbcCall listarViajesAprobados
                = new SimpleJdbcCall(jdbcTemplate)
                        .withCatalogName("PKG_RESERVAS")
                        .withProcedureName("SP_LISTAR_VIAJES_APROBADOS")
                        .declareParameters(
                                new SqlParameter(
                                        "P_ID_EMPLEADO",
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

                                    Map<String, Object> viaje
                                    = new HashMap<>();

                                    viaje.put(
                                            "ID_VIAJE",
                                            rs.getObject("ID_VIAJE")
                                    );

                                    viaje.put(
                                            "DESTINO",
                                            rs.getObject("DESTINO")
                                    );

                                    return viaje;
                                }
                        );

        Map<String, Object> parametrosViajes
                = new HashMap<>();

        parametrosViajes.put(
                "P_ID_EMPLEADO",
                idEmpleado
        );

        Map<String, Object> resultadoViajes
                = listarViajesAprobados.execute(
                        parametrosViajes
                );

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> viajes
                = (List<Map<String, Object>>) resultadoViajes.get("P_CURSOR");

        model.addAttribute(
                "viajes",
                viajes
        );

        /*
         * ============================================================
         * LISTAR VUELOS
         * ============================================================
         */
        SimpleJdbcCall listarVuelos
                = new SimpleJdbcCall(jdbcTemplate)
                        .withCatalogName("PKG_RESERVAS")
                        .withProcedureName("SP_LISTAR_VUELOS")
                        .declareParameters(
                                new SqlOutParameter(
                                        "P_CURSOR",
                                        Types.REF_CURSOR
                                )
                        )
                        .returningResultSet(
                                "P_CURSOR",
                                (rs, rowNum) -> {

                                    Map<String, Object> vuelo
                                    = new HashMap<>();

                                    vuelo.put(
                                            "ID_VUELO",
                                            rs.getObject("ID_VUELO")
                                    );

                                    vuelo.put(
                                            "ID_RESERVA",
                                            rs.getObject("ID_RESERVA")
                                    );

                                    vuelo.put(
                                            "AEROLINEA",
                                            rs.getObject("AEROLINEA")
                                    );

                                    vuelo.put(
                                            "NUMERO_VUELO",
                                            rs.getObject("NUMERO_VUELO")
                                    );

                                    vuelo.put(
                                            "ORIGEN",
                                            rs.getObject("ORIGEN")
                                    );

                                    vuelo.put(
                                            "DESTINO",
                                            rs.getObject("DESTINO")
                                    );

                                    vuelo.put(
                                            "FECHA_SALIDA",
                                            rs.getObject("FECHA_SALIDA")
                                    );

                                    vuelo.put(
                                            "FECHA_LLEGADA",
                                            rs.getObject("FECHA_LLEGADA")
                                    );

                                    return vuelo;
                                }
                        );

        Map<String, Object> resultadoVuelos
                = listarVuelos.execute();

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> vuelos
                = (List<Map<String, Object>>) resultadoVuelos.get("P_CURSOR");

        model.addAttribute(
                "vuelos",
                vuelos
        );

        /*
         * ============================================================
         * LISTAR HOSPEDAJES
         * ============================================================
         */
        SimpleJdbcCall listarHospedajes
                = new SimpleJdbcCall(jdbcTemplate)
                        .withCatalogName("PKG_RESERVAS")
                        .withProcedureName("SP_LISTAR_HOSPEDAJES")
                        .declareParameters(
                                new SqlOutParameter(
                                        "P_CURSOR",
                                        Types.REF_CURSOR
                                )
                        )
                        .returningResultSet(
                                "P_CURSOR",
                                (rs, rowNum) -> {

                                    Map<String, Object> hospedaje
                                    = new HashMap<>();

                                    hospedaje.put(
                                            "ID_HOSPEDAJE",
                                            rs.getObject("ID_HOSPEDAJE")
                                    );

                                    hospedaje.put(
                                            "ID_RESERVA",
                                            rs.getObject("ID_RESERVA")
                                    );

                                    hospedaje.put(
                                            "HOTEL",
                                            rs.getObject("HOTEL")
                                    );

                                    hospedaje.put(
                                            "DIRECCION",
                                            rs.getObject("DIRECCION")
                                    );

                                    hospedaje.put(
                                            "FECHA_ENTRADA",
                                            rs.getObject("FECHA_ENTRADA")
                                    );

                                    hospedaje.put(
                                            "FECHA_SALIDA",
                                            rs.getObject("FECHA_SALIDA")
                                    );

                                    hospedaje.put(
                                            "NUMERO_CONFIRMACION",
                                            rs.getObject("NUMERO_CONFIRMACION")
                                    );

                                    hospedaje.put(
                                            "COSTO_TOTAL",
                                            rs.getObject("COSTO_TOTAL")
                                    );

                                    return hospedaje;
                                }
                        );

        Map<String, Object> resultadoHospedajes
                = listarHospedajes.execute();

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> hospedajes
                = (List<Map<String, Object>>) resultadoHospedajes.get("P_CURSOR");

        model.addAttribute(
                "hospedajes",
                hospedajes
        );

        /*
         * ============================================================
         * LISTAR TRANSPORTES
         * ============================================================
         */
        SimpleJdbcCall listarTransportes
                = new SimpleJdbcCall(jdbcTemplate)
                        .withCatalogName("PKG_RESERVAS")
                        .withProcedureName("SP_LISTAR_TRANSPORTES")
                        .declareParameters(
                                new SqlOutParameter(
                                        "P_CURSOR",
                                        Types.REF_CURSOR
                                )
                        )
                        .returningResultSet(
                                "P_CURSOR",
                                (rs, rowNum) -> {

                                    Map<String, Object> transporte
                                    = new HashMap<>();

                                    transporte.put(
                                            "ID_TRANSPORTE",
                                            rs.getObject("ID_TRANSPORTE")
                                    );

                                    transporte.put(
                                            "ID_RESERVA",
                                            rs.getObject("ID_RESERVA")
                                    );

                                    transporte.put(
                                            "PROVEEDOR",
                                            rs.getObject("PROVEEDOR")
                                    );

                                    transporte.put(
                                            "TIPO_TRANSPORTE",
                                            rs.getObject("TIPO_TRANSPORTE")
                                    );

                                    transporte.put(
                                            "PUNTO_RECOGIDA",
                                            rs.getObject("PUNTO_RECOGIDA")
                                    );

                                    transporte.put(
                                            "PUNTO_DESTINO",
                                            rs.getObject("PUNTO_DESTINO")
                                    );

                                    transporte.put(
                                            "FECHA_HORA",
                                            rs.getObject("FECHA_HORA")
                                    );

                                    transporte.put(
                                            "COSTO_TOTAL",
                                            rs.getObject("COSTO_TOTAL")
                                    );

                                    return transporte;
                                }
                        );

        Map<String, Object> resultadoTransportes
                = listarTransportes.execute();

        @SuppressWarnings("unchecked")
        List<Map<String, Object>> transportes
                = (List<Map<String, Object>>) resultadoTransportes.get("P_CURSOR");

        model.addAttribute(
                "transportes",
                transportes
        );

        return "modulos/reservas";
    }


    /*
     * ================================================================
     * REGISTRAR RESERVA + DETALLE
     * ================================================================
     */
    @PostMapping("/reservas/registrar")
    public String registrarReserva(
            @RequestParam("idViaje") Integer idViaje,
            @RequestParam("tipoReserva") String tipoReserva,
            @RequestParam("costo") Double costo,
            @RequestParam("estadoReserva") String estadoReserva,
            @RequestParam("proveedor") String proveedor,
            @RequestParam("codigoReserva") String codigoReserva,
            @RequestParam(value = "aerolinea", required = false) String aerolinea,
            @RequestParam(value = "numeroVuelo", required = false) String numeroVuelo,
            @RequestParam(value = "origen", required = false) String origen,
            @RequestParam(value = "destino", required = false) String destino,
            @RequestParam(value = "fechaSalida", required = false) String fechaSalida,
            @RequestParam(value = "fechaLlegada", required = false) String fechaLlegada,
            @RequestParam(value = "hotel", required = false) String hotel,
            @RequestParam(value = "direccion", required = false) String direccion,
            @RequestParam(value = "fechaEntrada", required = false) String fechaEntrada,
            @RequestParam(value = "fechaSalidaHospedaje", required = false) String fechaSalidaHospedaje,
            @RequestParam(value = "numeroConfirmacion", required = false) String numeroConfirmacion,
            @RequestParam(value = "costoTotalHospedaje", required = false) Double costoTotalHospedaje,
            @RequestParam(value = "tipoTransporte", required = false) String tipoTransporte,
            @RequestParam(value = "puntoRecogida", required = false) String puntoRecogida,
            @RequestParam(value = "puntoDestino", required = false) String puntoDestino,
            @RequestParam(value = "fechaHora", required = false) String fechaHora,
            @RequestParam(value = "costoTotalTransporte", required = false) Double costoTotalTransporte) {


        /*
         * ------------------------------------------------------------
         * 1. CREAR RESERVA
         * ------------------------------------------------------------
         */
        SimpleJdbcCall insertarReserva
                = new SimpleJdbcCall(jdbcTemplate)
                        .withCatalogName("PKG_RESERVAS")
                        .withProcedureName("SP_INSERTAR_RESERVA")
                        .declareParameters(
                                new SqlParameter(
                                        "P_ID_VIAJE",
                                        Types.NUMERIC
                                ),
                                new SqlParameter(
                                        "P_TIPO_RESERVA",
                                        Types.VARCHAR
                                ),
                                new SqlParameter(
                                        "P_COSTO",
                                        Types.NUMERIC
                                ),
                                new SqlParameter(
                                        "P_ESTADO_RESERVA",
                                        Types.VARCHAR
                                ),
                                new SqlParameter(
                                        "P_PROVEEDOR",
                                        Types.VARCHAR
                                ),
                                new SqlParameter(
                                        "P_CODIGO_RESERVA",
                                        Types.VARCHAR
                                ),
                                new SqlOutParameter(
                                        "P_ID_RESERVA",
                                        Types.NUMERIC
                                )
                        );

        Map<String, Object> parametros
                = new HashMap<>();

        parametros.put(
                "P_ID_VIAJE",
                idViaje
        );

        parametros.put(
                "P_TIPO_RESERVA",
                tipoReserva
        );

        parametros.put(
                "P_COSTO",
                costo
        );

        parametros.put(
                "P_ESTADO_RESERVA",
                estadoReserva
        );

        parametros.put(
                "P_PROVEEDOR",
                proveedor
        );

        parametros.put(
                "P_CODIGO_RESERVA",
                codigoReserva
        );

        Map<String, Object> resultado
                = insertarReserva.execute(
                        parametros
                );

        Number idReservaGenerado
                = (Number) resultado.get("P_ID_RESERVA");


        /*
         * ------------------------------------------------------------
         * 2. INSERTAR DETALLE SEGÚN EL TIPO
         * ------------------------------------------------------------
         */
        if ("VUELO".equalsIgnoreCase(tipoReserva)) {

            SimpleJdbcCall insertarVuelo
                    = new SimpleJdbcCall(jdbcTemplate)
                            .withCatalogName("PKG_RESERVAS")
                            .withProcedureName("SP_INSERTAR_VUELO")
                            .declareParameters(
                                    new SqlParameter(
                                            "P_ID_RESERVA",
                                            Types.NUMERIC
                                    ),
                                    new SqlParameter(
                                            "P_AEROLINEA",
                                            Types.VARCHAR
                                    ),
                                    new SqlParameter(
                                            "P_NUMERO_VUELO",
                                            Types.VARCHAR
                                    ),
                                    new SqlParameter(
                                            "P_ORIGEN",
                                            Types.VARCHAR
                                    ),
                                    new SqlParameter(
                                            "P_DESTINO",
                                            Types.VARCHAR
                                    ),
                                    new SqlParameter(
                                            "P_FECHA_SALIDA",
                                            Types.TIMESTAMP
                                    ),
                                    new SqlParameter(
                                            "P_FECHA_LLEGADA",
                                            Types.TIMESTAMP
                                    ),
                                    new SqlOutParameter(
                                            "P_ID_VUELO",
                                            Types.NUMERIC
                                    )
                            );

            Map<String, Object> parametrosVuelo
                    = new HashMap<>();

            parametrosVuelo.put(
                    "P_ID_RESERVA",
                    idReservaGenerado
            );

            parametrosVuelo.put(
                    "P_AEROLINEA",
                    aerolinea
            );

            parametrosVuelo.put(
                    "P_NUMERO_VUELO",
                    numeroVuelo
            );

            parametrosVuelo.put(
                    "P_ORIGEN",
                    origen
            );

            parametrosVuelo.put(
                    "P_DESTINO",
                    destino
            );

            parametrosVuelo.put(
                    "P_FECHA_SALIDA",
                    Timestamp.valueOf(fechaSalida.replace("T", " ") + ":00"));

            parametrosVuelo.put(
                    "P_FECHA_LLEGADA",
                    Timestamp.valueOf(fechaLlegada.replace("T", " ") + ":00"));

            insertarVuelo.execute(
                    parametrosVuelo
            );

        } else if ("HOSPEDAJE".equalsIgnoreCase(tipoReserva)) {

            SimpleJdbcCall insertarHospedaje
                    = new SimpleJdbcCall(jdbcTemplate)
                            .withCatalogName("PKG_RESERVAS")
                            .withProcedureName("SP_INSERTAR_HOSPEDAJE")
                            .declareParameters(
                                    new SqlParameter(
                                            "P_ID_RESERVA",
                                            Types.NUMERIC
                                    ),
                                    new SqlParameter(
                                            "P_HOTEL",
                                            Types.VARCHAR
                                    ),
                                    new SqlParameter(
                                            "P_DIRECCION",
                                            Types.VARCHAR
                                    ),
                                    new SqlParameter(
                                            "P_FECHA_ENTRADA",
                                            Types.DATE
                                    ),
                                    new SqlParameter(
                                            "P_FECHA_SALIDA",
                                            Types.DATE
                                    ),
                                    new SqlParameter(
                                            "P_NUMERO_CONFIRMACION",
                                            Types.VARCHAR
                                    ),
                                    new SqlParameter(
                                            "P_COSTO_TOTAL",
                                            Types.NUMERIC
                                    ),
                                    new SqlOutParameter(
                                            "P_ID_HOSPEDAJE",
                                            Types.NUMERIC
                                    )
                            );

            Map<String, Object> parametrosHospedaje
                    = new HashMap<>();

            parametrosHospedaje.put(
                    "P_ID_RESERVA",
                    idReservaGenerado
            );

            parametrosHospedaje.put(
                    "P_HOTEL",
                    hotel
            );

            parametrosHospedaje.put(
                    "P_DIRECCION",
                    direccion
            );

            parametrosHospedaje.put(
                    "P_FECHA_ENTRADA",
                    fechaEntrada == null || fechaEntrada.trim().isEmpty()
                            ? null
                            : Date.valueOf(fechaEntrada)
            );

            parametrosHospedaje.put(
                    "P_FECHA_SALIDA",
                    fechaSalidaHospedaje == null || fechaSalidaHospedaje.trim().isEmpty()
                            ? null
                            : Date.valueOf(fechaSalidaHospedaje)
            );

            parametrosHospedaje.put(
                    "P_NUMERO_CONFIRMACION",
                    numeroConfirmacion
            );

            parametrosHospedaje.put(
                    "P_COSTO_TOTAL",
                    costoTotalHospedaje
            );

            insertarHospedaje.execute(
                    parametrosHospedaje
            );

        } else if ("TRANSPORTE".equalsIgnoreCase(tipoReserva)) {

            SimpleJdbcCall insertarTransporte
                    = new SimpleJdbcCall(jdbcTemplate)
                            .withCatalogName("PKG_RESERVAS")
                            .withProcedureName("SP_INSERTAR_TRANSPORTE")
                            .declareParameters(
                                    new SqlParameter(
                                            "P_ID_RESERVA",
                                            Types.NUMERIC
                                    ),
                                    new SqlParameter(
                                            "P_PROVEEDOR",
                                            Types.VARCHAR
                                    ),
                                    new SqlParameter(
                                            "P_TIPO_TRANSPORTE",
                                            Types.VARCHAR
                                    ),
                                    new SqlParameter(
                                            "P_PUNTO_RECOGIDA",
                                            Types.VARCHAR
                                    ),
                                    new SqlParameter(
                                            "P_PUNTO_DESTINO",
                                            Types.VARCHAR
                                    ),
                                    new SqlParameter(
                                            "P_FECHA_HORA",
                                            Types.TIMESTAMP
                                    ),
                                    new SqlParameter(
                                            "P_COSTO_TOTAL",
                                            Types.NUMERIC
                                    ),
                                    new SqlOutParameter(
                                            "P_ID_TRANSPORTE",
                                            Types.NUMERIC
                                    )
                            );

            Map<String, Object> parametrosTransporte
                    = new HashMap<>();

            parametrosTransporte.put(
                    "P_ID_RESERVA",
                    idReservaGenerado
            );

            parametrosTransporte.put(
                    "P_PROVEEDOR",
                    proveedor
            );

            parametrosTransporte.put(
                    "P_TIPO_TRANSPORTE",
                    tipoTransporte
            );

            parametrosTransporte.put(
                    "P_PUNTO_RECOGIDA",
                    puntoRecogida
            );

            parametrosTransporte.put(
                    "P_PUNTO_DESTINO",
                    puntoDestino
            );

            parametrosTransporte.put(
                    "P_FECHA_HORA",
                    fechaHora == null || fechaHora.trim().isEmpty()
                            ? null
                            : Timestamp.valueOf(fechaHora.replace("T", " ") + ":00")
            );

            parametrosTransporte.put(
                    "P_COSTO_TOTAL",
                    costoTotalTransporte
            );

            insertarTransporte.execute(
                    parametrosTransporte
            );
        }

        return "redirect:/modulos/reservas";
    }


    /*
     * ================================================================
     * EDITAR RESERVA
     * ================================================================
     */
    @PostMapping("/reservas/editar")
    public String editarReserva(
            @RequestParam("idReserva") Integer idReserva,
            @RequestParam("tipoReserva") String tipoReserva,
            @RequestParam("costo") Double costo,
            @RequestParam("estadoReserva") String estadoReserva,
            @RequestParam("proveedor") String proveedor,
            @RequestParam("codigoReserva") String codigoReserva) {

        SimpleJdbcCall editarReserva
                = new SimpleJdbcCall(jdbcTemplate)
                        .withCatalogName("PKG_RESERVAS")
                        .withProcedureName("SP_ACTUALIZAR_RESERVA")
                        .declareParameters(
                                new SqlParameter(
                                        "P_ID_RESERVA",
                                        Types.NUMERIC
                                ),
                                new SqlParameter(
                                        "P_TIPO_RESERVA",
                                        Types.VARCHAR
                                ),
                                new SqlParameter(
                                        "P_COSTO",
                                        Types.NUMERIC
                                ),
                                new SqlParameter(
                                        "P_ESTADO_RESERVA",
                                        Types.VARCHAR
                                ),
                                new SqlParameter(
                                        "P_PROVEEDOR",
                                        Types.VARCHAR
                                ),
                                new SqlParameter(
                                        "P_CODIGO_RESERVA",
                                        Types.VARCHAR
                                )
                        );

        Map<String, Object> parametros
                = new HashMap<>();

        parametros.put(
                "P_ID_RESERVA",
                idReserva
        );

        parametros.put(
                "P_TIPO_RESERVA",
                tipoReserva
        );

        parametros.put(
                "P_COSTO",
                costo
        );

        parametros.put(
                "P_ESTADO_RESERVA",
                estadoReserva
        );

        parametros.put(
                "P_PROVEEDOR",
                proveedor
        );

        parametros.put(
                "P_CODIGO_RESERVA",
                codigoReserva
        );

        editarReserva.execute(
                parametros
        );

        return "redirect:/modulos/reservas";
    }


    /*
     * ================================================================
     * ELIMINAR RESERVA
     * ================================================================
     */
    @PostMapping("/reservas/eliminar")
    public String eliminarReserva(
            @RequestParam("idReserva") Integer idReserva) {

        SimpleJdbcCall eliminarReserva
                = new SimpleJdbcCall(jdbcTemplate)
                        .withCatalogName("PKG_RESERVAS")
                        .withProcedureName("SP_ELIMINAR_RESERVA")
                        .declareParameters(
                                new SqlParameter(
                                        "P_ID_RESERVA",
                                        Types.NUMERIC
                                )
                        );

        Map<String, Object> parametros
                = new HashMap<>();

        parametros.put(
                "P_ID_RESERVA",
                idReserva
        );

        eliminarReserva.execute(
                parametros
        );

        return "redirect:/modulos/reservas";
    }
}