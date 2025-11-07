package com.example.analysis_service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "estadisticas_verificacion")
public class EstadisticasVerificacion {


    @Id
    @Column(name = "ev_codigo")
    private String codigo;

    @Column(name = "ev_verficacion")
    private String verificacion;

    @Column(name = "ev_porcentaje")
    private Double porcentaje;

    @Column(name = "ev_total_usuarios")
    private Integer totalUsuarios;

    @Column(name = "ev_fecha_actualizacion")
    private LocalDate fechaActualizacion;

    @Column(name = "ev_hora_actualizacion")
    private LocalTime horaActualizacion;

    public EstadisticasVerificacion() {
    }

    public EstadisticasVerificacion(String codigo, String verificacion, Double porcentaje, Integer totalUsuarios, LocalDate fechaActualizacion, LocalTime horaActualizacion) {
        this.codigo = codigo;
        this.verificacion = verificacion;
        this.porcentaje = porcentaje;
        this.totalUsuarios = totalUsuarios;
        this.fechaActualizacion = fechaActualizacion;
        this.horaActualizacion = horaActualizacion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getVerificacion() {
        return verificacion;
    }

    public void setVerificacion(String verificacion) {
        this.verificacion = verificacion;
    }

    public Double getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(Double porcentaje) {
        this.porcentaje = porcentaje;
    }

    public Integer getTotalUsuarios() {
        return totalUsuarios;
    }

    public void setTotalUsuarios(Integer totalUsuarios) {
        this.totalUsuarios = totalUsuarios;
    }

    public LocalDate getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(LocalDate fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public LocalTime getHoraActualizacion() {
        return horaActualizacion;
    }

    public void setHoraActualizacion(LocalTime horaActualizacion) {
        this.horaActualizacion = horaActualizacion;
    }
}
