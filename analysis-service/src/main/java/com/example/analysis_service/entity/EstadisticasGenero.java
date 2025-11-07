package com.example.analysis_service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.time.LocalTime;
@Entity
@Table(name = "estadisticas_genero")
public class EstadisticasGenero {

    @Id
    @Column(name = "eg_codigo")
    private String codigo;
    @Column(name = "eg_genero")
    private String genero;
    @Column(name = "eg_porcentaje")
    private Double porcentaje;
    @Column(name = "eg_total_usuarios")
    private Integer totalUsuarios; // ahora acepta null

    @Column(name = "eg_nuevo_semana")
    private Integer nuevosSemana;  // ahora acepta null

    @Column(name = "eg_fecha_actualizacion")
    private LocalDate fechaActualizacion;

    @Column(name = "eg_hora_actualizacion")
    private LocalTime horaActualizacion;

    public EstadisticasGenero(String codigo, LocalTime horaActualizacion, LocalDate fechaActualizacion, Integer nuevosSemana, Integer totalUsuarios, Double porcentaje, String genero) {
        this.codigo = codigo;
        this.horaActualizacion = horaActualizacion;
        this.fechaActualizacion = fechaActualizacion;
        this.nuevosSemana = nuevosSemana;
        this.totalUsuarios = totalUsuarios;
        this.porcentaje = porcentaje;
        this.genero = genero;
    }

    public EstadisticasGenero() {
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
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

    public Integer getNuevosSemana() {
        return nuevosSemana;
    }

    public void setNuevosSemana(Integer nuevosSemana) {
        this.nuevosSemana = nuevosSemana;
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
