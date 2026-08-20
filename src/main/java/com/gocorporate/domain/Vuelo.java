package com.gocorporate.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "VUELO")
public class Vuelo {

    @Id
    @Column(name = "ID_VUELO")
    @SequenceGenerator(name = "vuelo_seq", sequenceName = "SEQ_VUELO", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "vuelo_seq")
    private Long idVuelo;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_RESERVA", nullable = false, unique = true)
    private Reserva reserva;

    @Column(name = "AEROLINEA", nullable = false, length = 100)
    private String aerolinea;

    @Column(name = "NUMERO_VUELO", nullable = false, length = 20)
    private String numeroVuelo;

    @Column(name = "ORIGEN", nullable = false, length = 100)
    private String origen;

    @Column(name = "DESTINO", nullable = false, length = 100)
    private String destino;

    @Column(name = "FECHA_SALIDA", nullable = false)
    private LocalDateTime fechaSalida;

    @Column(name = "FECHA_LLEGADA", nullable = false)
    private LocalDateTime fechaLlegada;

    public Vuelo() {
    }

    public Long getIdVuelo() {
        return idVuelo;
    }

    public void setIdVuelo(Long idVuelo) {
        this.idVuelo = idVuelo;
    }

    public Reserva getReserva() {
        return reserva;
    }

    public void setReserva(Reserva reserva) {
        this.reserva = reserva;
    }

    public String getAerolinea() {
        return aerolinea;
    }

    public void setAerolinea(String aerolinea) {
        this.aerolinea = aerolinea;
    }

    public String getNumeroVuelo() {
        return numeroVuelo;
    }

    public void setNumeroVuelo(String numeroVuelo) {
        this.numeroVuelo = numeroVuelo;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public LocalDateTime getFechaSalida() {
        return fechaSalida;
    }

    public void setFechaSalida(LocalDateTime fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public LocalDateTime getFechaLlegada() {
        return fechaLlegada;
    }

    public void setFechaLlegada(LocalDateTime fechaLlegada) {
        this.fechaLlegada = fechaLlegada;
    }
}
