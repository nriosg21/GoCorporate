package com.gocorporate.domain;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "EMPLEADO")
public class Empleado {

    @Id
    @Column(name = "ID_EMPLEADO")
    @SequenceGenerator(name = "empleado_seq", sequenceName = "SEQ_EMPLEADO", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "empleado_seq")
    private Long idEmpleado;

    @Column(name = "NOMBRE", nullable = false, length = 100)
    private String nombre;

    @Column(name = "CORREO", nullable = false, unique = true, length = 100)
    private String correo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_DEPARTAMENTO", nullable = false)
    private Departamento departamento;

    @OneToOne(mappedBy = "empleado")
    private Usuario usuario;

    @OneToMany(mappedBy = "empleado")
    private List<SolicitudViaje> solicitudes;

    @OneToMany(mappedBy = "empleado")
    private List<Notificacion> notificaciones;

    public Empleado() {
    }

    public Long getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Long idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public List<SolicitudViaje> getSolicitudes() {
        return solicitudes;
    }

    public void setSolicitudes(List<SolicitudViaje> solicitudes) {
        this.solicitudes = solicitudes;
    }

    public List<Notificacion> getNotificaciones() {
        return notificaciones;
    }

    public void setNotificaciones(List<Notificacion> notificaciones) {
        this.notificaciones = notificaciones;
    }
}
