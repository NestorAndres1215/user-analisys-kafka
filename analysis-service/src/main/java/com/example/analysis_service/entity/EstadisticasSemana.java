package com.example.analysis_service.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "estadisticas_semana")
public class EstadisticasSemana {

    @Id
    @Column(name = "es_codigo", nullable = false, length = 36)
    private String codigo; // UUID o código secuencial

    @Column(name = "es_mes_anio", nullable = false, length = 6)
    private String mesAnio; // Formato MMYYYY (ej. 012025)

    @Column(name = "es_numero_semana", nullable = false)
    private Integer numeroSemana; // Número de la semana dentro del año

    @Column(name = "es_fecha_registro", nullable = false)
    private LocalDate fechaRegistro; // Fecha de inserción

    @Column(name = "es_primer_dia_semana", nullable = false)
    private LocalDate primerDiaSemana;

    @Column(name = "es_ultimo_dia_semana", nullable = false)
    private LocalDate ultimoDiaSemana;

    @Column(name = "es_total_registros", nullable = false)
    private Integer totalRegistros; // Total de usuarios registrados en la semana

    @Column(name = "es_porcentaje_cambio")
    private Double porcentajeCambio; // % cambio respecto a semana anterior

    @Column(name = "es_fecha_actualizacion")
    private LocalDate fechaActualizacion;

    @Column(name = "es_hora_actualizacion")
    private LocalTime horaActualizacion;

    // --- Getters y Setters ---

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getMesAnio() {
        return mesAnio;
    }

    public void setMesAnio(String mesAnio) {
        this.mesAnio = mesAnio;
    }

    public Integer getNumeroSemana() {
        return numeroSemana;
    }

    public void setNumeroSemana(Integer numeroSemana) {
        this.numeroSemana = numeroSemana;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public LocalDate getPrimerDiaSemana() {
        return primerDiaSemana;
    }

    public void setPrimerDiaSemana(LocalDate primerDiaSemana) {
        this.primerDiaSemana = primerDiaSemana;
    }

    public LocalDate getUltimoDiaSemana() {
        return ultimoDiaSemana;
    }

    public void setUltimoDiaSemana(LocalDate ultimoDiaSemana) {
        this.ultimoDiaSemana = ultimoDiaSemana;
    }

    public Integer getTotalRegistros() {
        return totalRegistros;
    }

    public void setTotalRegistros(Integer totalRegistros) {
        this.totalRegistros = totalRegistros;
    }

    public Double getPorcentajeCambio() {
        return porcentajeCambio;
    }

    public void setPorcentajeCambio(Double porcentajeCambio) {
        this.porcentajeCambio = porcentajeCambio;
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
