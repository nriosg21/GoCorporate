package com.gocorporate.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "RESERVA")
public class Reserva {

    //'''
    
    @Id
    @Column(name = "ID_RESERVA")
    @SequenceGenerator(name = "reserva_seq", sequenceName = "SEQ_RESERVA", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "reserva_seq")
    private Long idReserva;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_VIAJE", nullable = false)
    private Viaje viaje;

    @Column(name = "TIPO_RESERVA", nullable = false, length = 20)
    private String tipoReserva;

    @Column(name = "COSTO", nullable = false, precision = 12, scale = 2)
    private BigDecimal costo;


    @Column(name = "ESTADO_RESERVA", nullable = false, length = 20)
    private String estadoReserva = "PENDIENTE";
    @Column(name = "CODIGO_RESERVA", length = 50)
    private String codigoReserva;

    @OneToOne(mappedBy = "reserva")
    private Vuelo vuelo;

    @OneToOne(mappedBy = "reserva")
    private Hospedaje hospedaje;

    @OneToOne(mappedBy = "reserva")
    private Transporte transporte;

    public Reserva() {
    }

    public Long getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(Long idReserva) {
        this.idReserva = idReserva;
    }

    public Viaje getViaje() {
        return viaje;
    }

    public void setViaje(Viaje viaje) {
        this.viaje = viaje;
    }

    public String getTipoReserva() {
        return tipoReserva;
    }

    public void setTipoReserva(String tipoReserva) {
        this.tipoReserva = tipoReserva;
    }

    public BigDecimal getCosto() {
        return costo;
    }

    public void setCosto(BigDecimal costo) {
        this.costo = costo;
    }

    public String getEstadoReserva() {
        return estadoReserva;
    }

    public void setEstadoReserva(String estadoReserva) {
        this.estadoReserva = estadoReserva;
    }

    public String getCodigoReserva() {
        return codigoReserva;
    }

    public void setCodigoReserva(String codigoReserva) {
        this.codigoReserva = codigoReserva;
    }

    public Vuelo getVuelo() {
        return vuelo;
    }

    public void setVuelo(Vuelo vuelo) {
        this.vuelo = vuelo;
    }

    public Hospedaje getHospedaje() {
        return hospedaje;
    }

    public void setHospedaje(Hospedaje hospedaje) {
        this.hospedaje = hospedaje;
    }

    public Transporte getTransporte() {
        return transporte;
    }

    public void setTransporte(Transporte transporte) {
        this.transporte = transporte;
    }
}
