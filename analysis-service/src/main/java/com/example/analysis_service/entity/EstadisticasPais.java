package com.example.analysis_service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "estadisticas_pais")
public class EstadisticasPais {

    @Id
    @Column(name = "ep_codigo")
    private String codigo;
    @Column(name = "ep_pais")
    private String pais;
    @Column(name = "ep_porcentaje")
    private Double porcentaje;
    @Column(name = "ep_total_usuarios")
    private int totalUsuarios;      // opcional, para conteo absoluto
    @Column(name = "ep_nuevo_semana")
    private int nuevosSemana;       // opcional, nuevos usuarios de la semana

    @Column(name = "ep_fecha_actualizacion")
    private LocalDate fechaActualizacion;

    @Column(name = "ep_hora_actualizacion")
    private LocalTime horaActualizacion;

    public EstadisticasPais(String codigo, String pais, Double porcentaje, int totalUsuarios, int nuevosSemana, LocalDate fechaActualizacion, LocalTime horaActualizacion) {
        this.codigo = codigo;
        this.pais = pais;
        this.porcentaje = porcentaje;
        this.totalUsuarios = totalUsuarios;
        this.nuevosSemana = nuevosSemana;
        this.fechaActualizacion = fechaActualizacion;
        this.horaActualizacion = horaActualizacion;
    }

    public EstadisticasPais() {
    }

    @Override
    public String toString() {
        return "EstadisticasPais{" +
                "codigo='" + codigo + '\'' +
                ", pais='" + pais + '\'' +
                ", porcentaje=" + porcentaje +
                ", totalUsuarios=" + totalUsuarios +
                ", nuevosSemana=" + nuevosSemana +
                ", fechaActualizacion=" + fechaActualizacion +
                ", horaActualizacion=" + horaActualizacion +
                '}';
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public Double getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(Double porcentaje) {
        this.porcentaje = porcentaje;
    }

    public int getTotalUsuarios() {
        return totalUsuarios;
    }

    public void setTotalUsuarios(int totalUsuarios) {
        this.totalUsuarios = totalUsuarios;
    }

    public int getNuevosSemana() {
        return nuevosSemana;
    }

    public void setNuevosSemana(int nuevosSemana) {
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
