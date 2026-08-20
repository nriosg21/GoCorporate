package com.gocorporate.domain;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "DEPARTAMENTO")
public class Departamento {

    @Id
    @Column(name = "ID_DEPARTAMENTO")
    @SequenceGenerator(name = "departamento_seq", sequenceName = "SEQ_DEPARTAMENTO", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "departamento_seq")
    private Long idDepartamento;

    @Column(name = "NOMBRE_DEPARTAMENTO", nullable = false, unique = true, length = 100)
    private String nombreDepartamento;

    @OneToMany(mappedBy = "departamento")
    private List<Empleado> empleados;

    public Departamento() {
    }

    public Long getIdDepartamento() {
        return idDepartamento;
    }

    public void setIdDepartamento(Long idDepartamento) {
        this.idDepartamento = idDepartamento;
    }

    public String getNombreDepartamento() {
        return nombreDepartamento;
    }

    public void setNombreDepartamento(String nombreDepartamento) {
        this.nombreDepartamento = nombreDepartamento;
    }

    public List<Empleado> getEmpleados() {
        return empleados;
    }

    public void setEmpleados(List<Empleado> empleados) {
        this.empleados = empleados;
    }
}
