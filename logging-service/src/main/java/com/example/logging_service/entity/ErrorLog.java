package com.example.logging_service.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "error_log")
public class ErrorLog {


    @Id
    @Column(name = "el_codigo")
    private String codigo;
    @Column(name = "el_username_id")
    private String codigoUsuario;
    @Column(name = "el_username")
    private String usuario;
    @Column(name = "el_rol")
    private String rol;
    @Column(name = "el_servicio")
    private String servicio;
    @Column(name = "el_accion")
    private String accion;
    @Column(name = "el_nivel")
    private String nivel;
    @Column(name = "el_mensaje")
    private String mensaje;
    @Column(name = "el_fecha_error")
    private LocalDate fecha;
    @Column(name = "el_hora_error")
    private LocalTime hora;

    public ErrorLog(String codigo, String codigoUsuario, String usuario, String rol, String servicio, String accion, String nivel, String mensaje, LocalDate fecha, LocalTime hora) {
        this.codigo = codigo;
        this.codigoUsuario = codigoUsuario;
        this.usuario = usuario;
        this.rol = rol;
        this.servicio = servicio;
        this.accion = accion;
        this.nivel = nivel;
        this.mensaje = mensaje;
        this.fecha = fecha;
        this.hora = hora;
    }

    public ErrorLog() {
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCodigoUsuario() {
        return codigoUsuario;
    }

    public void setCodigoUsuario(String codigoUsuario) {
        this.codigoUsuario = codigoUsuario;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    public String getAccion() {
        return accion;
    }

    public void setAccion(String accion) {
        this.accion = accion;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }
}
