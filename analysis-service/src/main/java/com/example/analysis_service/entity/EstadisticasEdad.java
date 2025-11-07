package com.example.analysis_service.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "estadisticas_edad")
public class EstadisticasEdad {

    @Id
    @Column(name = "ee_codigo")
    private String codigo;
    @Column(name = "ee_rango_edad")
    private String rangoEdad;
    @Column(name = "ee_porcentaje")
    private Double porcentaje;
    @Column(name = "ee_total_usuarios")
    private Integer totalUsuarios; // ahora acepta null

    @Column(name = "ee_nuevo_semana")
    private Integer nuevosSemana;  // ahora acepta null

    @Column(name = "ee_fecha_actualizacion")
    private LocalDate fechaActualizacion;

    @Column(name = "ee_hora_actualizacion")
    private LocalTime horaActualizacion;


    public EstadisticasEdad(String codigo, String rangoEdad, Double porcentaje, Integer totalUsuarios, Integer nuevosSemana, LocalDate fechaActualizacion, LocalTime horaActualizacion) {
        this.codigo = codigo;
        this.rangoEdad = rangoEdad;
        this.porcentaje = porcentaje;
        this.totalUsuarios = totalUsuarios;
        this.nuevosSemana = nuevosSemana;
        this.fechaActualizacion = fechaActualizacion;
        this.horaActualizacion = horaActualizacion;
    }

    public EstadisticasEdad() {
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getRangoEdad() {
        return rangoEdad;
    }

    public void setRangoEdad(String rangoEdad) {
        this.rangoEdad = rangoEdad;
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
