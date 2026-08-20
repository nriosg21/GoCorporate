package com.gocorporate.domain;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "VIAJE")
public class Viaje {

    @Id
    @Column(name = "ID_VIAJE")
    @SequenceGenerator(name = "viaje_seq", sequenceName = "SEQ_VIAJE", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "viaje_seq")
    private Long idViaje;

    // 1:1 -- una solicitud aprobada da origen a un único viaje
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_SOLICITUD", nullable = false, unique = true)
    private SolicitudViaje solicitud;

    @Column(name = "FECHA_INICIO", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "FECHA_FIN", nullable = false)
    private LocalDate fechaFin;

    @Column(name = "ESTADO_VIAJE", nullable = false, length = 20)
    private String estadoViaje;
    
    @OneToMany(mappedBy = "viaje")
    private List<Reserva> reservas;

    @OneToMany(mappedBy = "viaje")
    private List<Gasto> gastos;

    @OneToMany(mappedBy = "viaje")
    private List<Notificacion> notificaciones;

    public Viaje() {
    }

    public Long getIdViaje() {
        return idViaje;
    }

    public void setIdViaje(Long idViaje) {
        this.idViaje = idViaje;
    }

    public SolicitudViaje getSolicitud() {
        return solicitud;
    }

    public void setSolicitud(SolicitudViaje solicitud) {
        this.solicitud = solicitud;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getEstadoViaje() {
        return estadoViaje;
    }

    public void setEstadoViaje(String estadoViaje) {
        this.estadoViaje = estadoViaje;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public void setReservas(List<Reserva> reservas) {
        this.reservas = reservas;
    }

    public List<Gasto> getGastos() {
        return gastos;
    }

    public void setGastos(List<Gasto> gastos) {
        this.gastos = gastos;
    }

    public List<Notificacion> getNotificaciones() {
        return notificaciones;
    }

    public void setNotificaciones(List<Notificacion> notificaciones) {
        this.notificaciones = notificaciones;
    }
}
