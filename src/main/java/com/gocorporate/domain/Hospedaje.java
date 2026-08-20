package com.gocorporate.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "HOSPEDAJE")
public class Hospedaje {

    @Id
    @Column(name = "ID_HOSPEDAJE")
    @SequenceGenerator(name = "hospedaje_seq", sequenceName = "SEQ_HOSPEDAJE", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "hospedaje_seq")
    private Long idHospedaje;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_RESERVA", nullable = false, unique = true)
    private Reserva reserva;

    @Column(name = "HOTEL", nullable = false, length = 150)
    private String hotel;

    @Column(name = "FECHA_ENTRADA", nullable = false)
    private LocalDate fechaEntrada;

    @Column(name = "FECHA_SALIDA", nullable = false)
    private LocalDate fechaSalida;

    @Column(name = "COSTO_TOTAL", nullable = false, precision = 12, scale = 2)
    private BigDecimal costoTotal;

    @Column(name = "DIRECCION", length = 200)
    private String direccion;

    @Column(name = "CONFIRMACION", length = 50)
    private String confirmacion;

    public Hospedaje() {
    }

    public Long getIdHospedaje() {
        return idHospedaje;
    }

    public void setIdHospedaje(Long idHospedaje) {
        this.idHospedaje = idHospedaje;
    }

    public Reserva getReserva() {
        return reserva;
    }

    public void setReserva(Reserva reserva) {
        this.reserva = reserva;
    }

    public String getHotel() {
        return hotel;
    }

    public void setHotel(String hotel) {
        this.hotel = hotel;
    }

    public LocalDate getFechaEntrada() {
        return fechaEntrada;
    }

    public void setFechaEntrada(LocalDate fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }

    public LocalDate getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDate fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public BigDecimal getCostoTotal() {
        return costoTotal;
    }

    public void setCostoTotal(BigDecimal costoTotal) {
        this.costoTotal = costoTotal;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getConfirmacion() {
        return confirmacion;
    }

    public void setConfirmacion(String confirmacion) {
        this.confirmacion = confirmacion;
    }
}
