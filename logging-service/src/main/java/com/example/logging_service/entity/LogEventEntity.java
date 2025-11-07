package com.example.logging_service.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "log_event")
public class LogEventEntity {
    @Id
    @Column(name = "le_codigo")
    private String codigo;
    @Column(name = "le_username_id")
    private String codigoUsuario;
    @Column(name = "le_username")
    private String usuario;
    @Column(name = "le_rol")
    private String rol;
    @Column(name = "le_servicio")
    private String servicio;
    @Column(name = "le_accion")
    private String accion;
    @Column(name = "le_nivel")
    private String nivel;
    @Column(name = "le_mensaje")
    private String mensaje;
    @Column(name = "le_fecha_log")
    private LocalDate fecha;
    @Column(name = "le_hora_log")
    private LocalTime hora;

    public LogEventEntity(LocalTime hora, LocalDate fecha, String mensaje, String nivel, String accion, String servicio, String rol, String usuario, String codigoUsuario, String codigo) {
        this.hora = hora;
        this.fecha = fecha;
        this.mensaje = mensaje;
        this.nivel = nivel;
        this.accion = accion;
        this.servicio = servicio;
        this.rol = rol;
        this.usuario = usuario;
        this.codigoUsuario = codigoUsuario;
        this.codigo = codigo;
    }

    public LogEventEntity() {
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
