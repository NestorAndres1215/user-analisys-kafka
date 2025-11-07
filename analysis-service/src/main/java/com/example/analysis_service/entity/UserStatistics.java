package com.example.analysis_service.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_statistics")
public class UserStatistics {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double porcentajeHombres;
    private double porcentajeMujeres;

    private int registradosSemanaActual;
    private int registradosSemanaPasada;

    private double porcentajePeru;
    private double porcentajeMexico;
    private double porcentajeColombia;

    private int promedioEdad;
    private double porcentajeEdad18a25;
    private double porcentajeEdad26a35;
    private double porcentajeEdad36mas;

    private long totalUsuarios;
    private long nuevosSemana;

    private double porcentajeActivos;
    private double porcentajeInactivos;
    private double porcentajeSuspendidos;
    private double porcentajeBloqueados;

    private LocalDateTime ultimaActualizacion;


    public UserStatistics(Long id, double porcentajeHombres, double porcentajeMujeres, int registradosSemanaActual, int registradosSemanaPasada, double porcentajePeru, double porcentajeMexico, double porcentajeColombia, int promedioEdad, double porcentajeEdad18a25, double porcentajeEdad26a35, double porcentajeEdad36mas, long totalUsuarios, long nuevosSemana, double porcentajeActivos, double porcentajeInactivos, double porcentajeSuspendidos, double porcentajeBloqueados, LocalDateTime ultimaActualizacion) {
        this.id = id;
        this.porcentajeHombres = porcentajeHombres;
        this.porcentajeMujeres = porcentajeMujeres;
        this.registradosSemanaActual = registradosSemanaActual;
        this.registradosSemanaPasada = registradosSemanaPasada;
        this.porcentajePeru = porcentajePeru;
        this.porcentajeMexico = porcentajeMexico;
        this.porcentajeColombia = porcentajeColombia;
        this.promedioEdad = promedioEdad;
        this.porcentajeEdad18a25 = porcentajeEdad18a25;
        this.porcentajeEdad26a35 = porcentajeEdad26a35;
        this.porcentajeEdad36mas = porcentajeEdad36mas;
        this.totalUsuarios = totalUsuarios;
        this.nuevosSemana = nuevosSemana;
        this.porcentajeActivos = porcentajeActivos;
        this.porcentajeInactivos = porcentajeInactivos;
        this.porcentajeSuspendidos = porcentajeSuspendidos;
        this.porcentajeBloqueados = porcentajeBloqueados;
        this.ultimaActualizacion = ultimaActualizacion;
    }

    public UserStatistics() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getPorcentajeHombres() {
        return porcentajeHombres;
    }

    public void setPorcentajeHombres(double porcentajeHombres) {
        this.porcentajeHombres = porcentajeHombres;
    }

    public double getPorcentajeMujeres() {
        return porcentajeMujeres;
    }

    public void setPorcentajeMujeres(double porcentajeMujeres) {
        this.porcentajeMujeres = porcentajeMujeres;
    }

    public int getRegistradosSemanaActual() {
        return registradosSemanaActual;
    }

    public void setRegistradosSemanaActual(int registradosSemanaActual) {
        this.registradosSemanaActual = registradosSemanaActual;
    }

    public int getRegistradosSemanaPasada() {
        return registradosSemanaPasada;
    }

    public void setRegistradosSemanaPasada(int registradosSemanaPasada) {
        this.registradosSemanaPasada = registradosSemanaPasada;
    }

    public double getPorcentajePeru() {
        return porcentajePeru;
    }

    public void setPorcentajePeru(double porcentajePeru) {
        this.porcentajePeru = porcentajePeru;
    }

    public double getPorcentajeMexico() {
        return porcentajeMexico;
    }

    public void setPorcentajeMexico(double porcentajeMexico) {
        this.porcentajeMexico = porcentajeMexico;
    }

    public double getPorcentajeColombia() {
        return porcentajeColombia;
    }

    public void setPorcentajeColombia(double porcentajeColombia) {
        this.porcentajeColombia = porcentajeColombia;
    }

    public int getPromedioEdad() {
        return promedioEdad;
    }

    public void setPromedioEdad(int promedioEdad) {
        this.promedioEdad = promedioEdad;
    }

    public double getPorcentajeEdad18a25() {
        return porcentajeEdad18a25;
    }

    public void setPorcentajeEdad18a25(double porcentajeEdad18a25) {
        this.porcentajeEdad18a25 = porcentajeEdad18a25;
    }

    public double getPorcentajeEdad26a35() {
        return porcentajeEdad26a35;
    }

    public void setPorcentajeEdad26a35(double porcentajeEdad26a35) {
        this.porcentajeEdad26a35 = porcentajeEdad26a35;
    }

    public double getPorcentajeEdad36mas() {
        return porcentajeEdad36mas;
    }

    public void setPorcentajeEdad36mas(double porcentajeEdad36mas) {
        this.porcentajeEdad36mas = porcentajeEdad36mas;
    }

    public long getTotalUsuarios() {
        return totalUsuarios;
    }

    public void setTotalUsuarios(long totalUsuarios) {
        this.totalUsuarios = totalUsuarios;
    }

    public long getNuevosSemana() {
        return nuevosSemana;
    }

    public void setNuevosSemana(long nuevosSemana) {
        this.nuevosSemana = nuevosSemana;
    }

    public double getPorcentajeActivos() {
        return porcentajeActivos;
    }

    public void setPorcentajeActivos(double porcentajeActivos) {
        this.porcentajeActivos = porcentajeActivos;
    }

    public double getPorcentajeInactivos() {
        return porcentajeInactivos;
    }

    public void setPorcentajeInactivos(double porcentajeInactivos) {
        this.porcentajeInactivos = porcentajeInactivos;
    }

    public double getPorcentajeSuspendidos() {
        return porcentajeSuspendidos;
    }

    public void setPorcentajeSuspendidos(double porcentajeSuspendidos) {
        this.porcentajeSuspendidos = porcentajeSuspendidos;
    }

    public double getPorcentajeBloqueados() {
        return porcentajeBloqueados;
    }

    public void setPorcentajeBloqueados(double porcentajeBloqueados) {
        this.porcentajeBloqueados = porcentajeBloqueados;
    }

    public LocalDateTime getUltimaActualizacion() {
        return ultimaActualizacion;
    }

    public void setUltimaActualizacion(LocalDateTime ultimaActualizacion) {
        this.ultimaActualizacion = ultimaActualizacion;
    }
}