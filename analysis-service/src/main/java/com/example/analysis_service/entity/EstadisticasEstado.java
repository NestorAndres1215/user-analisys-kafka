package com.example.analysis_service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "estadisticas_estado")
public class EstadisticasEstado {
    @Id
    @Column(name = "eest_codigo")
    private String codigo;
    @Column(name = "eest_estado")
    private String estado;
    @Column(name = "eest_porcentaje")
    private Double porcentaje;
    @Column(name = "eest_total_usuarios")
    private Integer totalUsuarios; // ahora acepta null

    @Column(name = "eest_nuevo_semana")
    private Integer nuevosSemana;  // ahora acepta null

    @Column(name = "eest_fecha_actualizacion")
    private LocalDate fechaActualizacion;

    @Column(name = "eest_hora_actualizacion")
    private LocalTime horaActualizacion;

    public EstadisticasEstado(String codigo, String estado, Double porcentaje, Integer totalUsuarios, Integer nuevosSemana, LocalDate fechaActualizacion, LocalTime horaActualizacion) {
        this.codigo = codigo;
        this.estado = estado;
        this.porcentaje = porcentaje;
        this.totalUsuarios = totalUsuarios;
        this.nuevosSemana = nuevosSemana;
        this.fechaActualizacion = fechaActualizacion;
        this.horaActualizacion = horaActualizacion;
    }

    public EstadisticasEstado() {
    }

    public LocalTime getHoraActualizacion() {
        return horaActualizacion;
    }

    public void setHoraActualizacion(LocalTime horaActualizacion) {
        this.horaActualizacion = horaActualizacion;
    }

    public LocalDate getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(LocalDate fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public Integer getNuevosSemana() {
        return nuevosSemana;
    }

    public void setNuevosSemana(Integer nuevosSemana) {
        this.nuevosSemana = nuevosSemana;
    }

    public Integer getTotalUsuarios() {
        return totalUsuarios;
    }

    public void setTotalUsuarios(Integer totalUsuarios) {
        this.totalUsuarios = totalUsuarios;
    }

    public Double getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(Double porcentaje) {
        this.porcentaje = porcentaje;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
}
