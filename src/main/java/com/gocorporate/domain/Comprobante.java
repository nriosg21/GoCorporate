package com.gocorporate.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "COMPROBANTE")
public class Comprobante {

    @Id
    @Column(name = "ID_COMPROBANTE")
    @SequenceGenerator(name = "comprobante_seq", sequenceName = "SEQ_COMPROBANTE", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "comprobante_seq")
    private Long idComprobante;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_GASTO", nullable = false)
    private Gasto gasto;

    // Guarda la ruta o nombre del archivo subido (PDF/JPG/PNG)
    @Column(name = "ARCHIVO", nullable = false, length = 255)
    private String archivo;

    @Column(name = "FECHA_CARGA", nullable = false)
    private LocalDateTime fechaCarga;

    public Comprobante() {
    }

    public Long getIdComprobante() {
        return idComprobante;
    }

    public void setIdComprobante(Long idComprobante) {
        this.idComprobante = idComprobante;
    }

    public Gasto getGasto() {
        return gasto;
    }

    public void setGasto(Gasto gasto) {
        this.gasto = gasto;
    }

    public String getArchivo() {
        return archivo;
    }

    public void setArchivo(String archivo) {
        this.archivo = archivo;
    }

    public LocalDateTime getFechaCarga() {
        return fechaCarga;
    }

    public void setFechaCarga(LocalDateTime fechaCarga) {
        this.fechaCarga = fechaCarga;
    }
}
