package com.gocorporate.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "SOLICITUD_VIAJE")
public class SolicitudViaje {

    @Id
    @Column(name = "ID_SOLICITUD")
    @SequenceGenerator(name = "solicitud_seq", sequenceName = "SEQ_SOLICITUD_VIAJE", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "solicitud_seq")
    private Long idSolicitud;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_EMPLEADO", nullable = false)
    private Empleado empleado;

    @Column(name = "DESTINO", nullable = false, length = 150)
    private String destino;

    @Column(name = "FECHA_SALIDA", nullable = false)
    private LocalDate fechaSalida;

    @Column(name = "FECHA_REGRESO", nullable = false)
    private LocalDate fechaRegreso;

    @Column(name = "MOTIVO", nullable = false, length = 255)
    private String motivo;

    @Column(name = "PRESUPUESTO_ESTIMADO", nullable = false, precision = 12, scale = 2)
    private BigDecimal presupuestoEstimado;

    @Column(name = "ESTADO", nullable = false, length = 20)
    private String estado;

    @Column(name = "TIPO_VIAJE", nullable = false, length = 20)
    private String tipoViaje;

    @Column(name = "OBSERVACIONES", length = 500)
    private String observaciones;

    @OneToOne(mappedBy = "solicitud")
    private Aprobacion aprobacion;

    @OneToOne(mappedBy = "solicitud")
    private Viaje viaje;

    public SolicitudViaje() {
    }

    public Long getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(Long idSolicitud) {
        this.idSolicitud = idSolicitud;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public LocalDate getFechaRegreso() {
        return fechaRegreso;
    }

    public void setFechaRegreso(LocalDate fechaRegreso) {
        this.fechaRegreso = fechaRegreso;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public BigDecimal getPresupuestoEstimado() {
        return presupuestoEstimado;
    }

    public void setPresupuestoEstimado(BigDecimal presupuestoEstimado) {
        this.presupuestoEstimado = presupuestoEstimado;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getTipoViaje() {
        return tipoViaje;
    }

    public void setTipoViaje(String tipoViaje) {
        this.tipoViaje = tipoViaje;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Aprobacion getAprobacion() {
        return aprobacion;
    }

    public void setAprobacion(Aprobacion aprobacion) {
        this.aprobacion = aprobacion;
    }

    public Viaje getViaje() {
        return viaje;
    }

    public void setViaje(Viaje viaje) {
        this.viaje = viaje;
    }
}
