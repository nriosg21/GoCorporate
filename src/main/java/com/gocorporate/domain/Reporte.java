package com.gocorporate.domain;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Reporte {

    private String empleado;
    private String departamento;
    private String destino;
    private LocalDate fechaViaje;
    private BigDecimal presupuesto;
    private BigDecimal gastoReal;
    private String estado;

    public Reporte() {
    }

    public String getEmpleado() {
        return empleado;
    }

    public void setEmpleado(String empleado) {
        this.empleado = empleado;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public LocalDate getFechaViaje() {
        return fechaViaje;
    }

    public void setFechaViaje(LocalDate fechaViaje) {
        this.fechaViaje = fechaViaje;
    }

    public BigDecimal getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(BigDecimal presupuesto) {
        this.presupuesto = presupuesto;
    }

    public BigDecimal getGastoReal() {
        return gastoReal;
    }

    public void setGastoReal(BigDecimal gastoReal) {
        this.gastoReal = gastoReal;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}