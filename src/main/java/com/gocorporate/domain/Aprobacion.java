package com.gocorporate.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "APROBACION")
public class Aprobacion {

    @Id
    @Column(name = "ID_APROBACION")
    @SequenceGenerator(name = "aprobacion_seq", sequenceName = "SEQ_APROBACION", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "aprobacion_seq")
    private Long idAprobacion;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_SOLICITUD", nullable = false, unique = true)
    private SolicitudViaje solicitud;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_USUARIO_APROBADOR", nullable = false)
    private Usuario usuarioAprobador;

    @Column(name = "ESTADO_APROBACION", nullable = false, length = 20)
    private String estadoAprobacion;

    @Column(name = "COMENTARIO", length = 255)
    private String comentario;

    @Column(name = "FECHA_APROBACION", nullable = false)
    private LocalDateTime fechaAprobacion;

    public Aprobacion() {
    }

    public Long getIdAprobacion() {
        return idAprobacion;
    }

    public void setIdAprobacion(Long idAprobacion) {
        this.idAprobacion = idAprobacion;
    }

    public SolicitudViaje getSolicitud() {
        return solicitud;
    }

    public void setSolicitud(SolicitudViaje solicitud) {
        this.solicitud = solicitud;
    }

    public Usuario getUsuarioAprobador() {
        return usuarioAprobador;
    }

    public void setUsuarioAprobador(Usuario usuarioAprobador) {
        this.usuarioAprobador = usuarioAprobador;
    }

    public String getEstadoAprobacion() {
        return estadoAprobacion;
    }

    public void setEstadoAprobacion(String estadoAprobacion) {
        this.estadoAprobacion = estadoAprobacion;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public LocalDateTime getFechaAprobacion() {
        return fechaAprobacion;
    }

    public void setFechaAprobacion(LocalDateTime fechaAprobacion) {
        this.fechaAprobacion = fechaAprobacion;
    }
}
