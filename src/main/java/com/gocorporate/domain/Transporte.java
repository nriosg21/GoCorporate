package com.gocorporate.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "TRANSPORTE")
public class Transporte {

    @Id
    @Column(name = "ID_TRANSPORTE")
    @SequenceGenerator(name = "transporte_seq", sequenceName = "SEQ_TRANSPORTE", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "transporte_seq")
    private Long idTransporte;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_RESERVA", nullable = false, unique = true)
    private Reserva reserva;

    @Column(name = "PROVEEDOR", nullable = false, length = 100)
    private String proveedor;

    @Column(name = "TIPO_TRANSPORTE", nullable = false, length = 50)
    private String tipoTransporte;

    @Column(name = "COSTO_TOTAL", nullable = false, precision = 12, scale = 2)
    private BigDecimal costoTotal;

    @Column(name = "PUNTO_RECOGIDA", length = 150)
    private String puntoRecogida;

    @Column(name = "PUNTO_DESTINO", length = 150)
    private String puntoDestino;

    @Column(name = "FECHA_TRANSPORTE")
    private LocalDateTime fechaTransporte;

    public Transporte() {
    }

    public Long getIdTransporte() {
        return idTransporte;
    }

    public void setIdTransporte(Long idTransporte) {
        this.idTransporte = idTransporte;
    }

    public Reserva getReserva() {
        return reserva;
    }

    public void setReserva(Reserva reserva) {
        this.reserva = reserva;
    }

    public String getProveedor() {
        return proveedor;
    }

    public void setProveedor(String proveedor) {
        this.proveedor = proveedor;
    }

    public String getTipoTransporte() {
        return tipoTransporte;
    }

    public void setTipoTransporte(String tipoTransporte) {
        this.tipoTransporte = tipoTransporte;
    }

    public BigDecimal getCostoTotal() {
        return costoTotal;
    }

    public void setCostoTotal(BigDecimal costoTotal) {
        this.costoTotal = costoTotal;
    }

    public String getPuntoRecogida() {
        return puntoRecogida;
    }

    public void setPuntoRecogida(String puntoRecogida) {
        this.puntoRecogida = puntoRecogida;
    }

    public String getPuntoDestino() {
        return puntoDestino;
    }

    public void setPuntoDestino(String puntoDestino) {
        this.puntoDestino = puntoDestino;
    }

    public LocalDateTime getFechaTransporte() {
        return fechaTransporte;
    }

    public void setFechaTransporte(LocalDateTime fechaTransporte) {
        this.fechaTransporte = fechaTransporte;
    }
}
