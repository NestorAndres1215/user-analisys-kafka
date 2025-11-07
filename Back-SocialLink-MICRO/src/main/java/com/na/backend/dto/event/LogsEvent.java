package com.na.backend.dto.event;

import java.time.LocalDate;
import java.time.LocalTime;

public class LogsEvent {
    private String codigo;           // ID único del log
    private String codigoUsuario;  // ID del usuario involucrado
    private String usuario;        // Nombre o username del usuario
    private String rol;            // Rol del usuario (NORMAL, ADMIN, MODERADOR)
    private String servicio;       // Qué microservicio generó el log
    private String mensaje;        // Detalles del evento o error
    private String accion;         // Acción realizada (login, envio_encuesta, etc.)
    private String nivel;          // Nivel: INFO, WARN, ERROR
    private LocalTime hora;           // Hora del evento
    private LocalDate fecha;          // Fecha del evento


    public LogsEvent(String codigo, LocalDate fecha, LocalTime hora, String nivel, String accion, String mensaje, String servicio, String rol, String usuario, String codigoUsuario) {
        this.codigo = codigo;
        this.fecha = fecha;
        this.hora = hora;
        this.nivel = nivel;
        this.accion = accion;
        this.mensaje = mensaje;
        this.servicio = servicio;
        this.rol = rol;
        this.usuario = usuario;
        this.codigoUsuario = codigoUsuario;
    }

    public LogsEvent() {
    }

    @Override
    public String toString() {
        return "LogsEvent{" +
                "codigo='" + codigo + '\'' +
                ", codigoUsuario='" + codigoUsuario + '\'' +
                ", usuario='" + usuario + '\'' +
                ", rol='" + rol + '\'' +
                ", servicio='" + servicio + '\'' +
                ", mensaje='" + mensaje + '\'' +
                ", accion='" + accion + '\'' +
                ", nivel='" + nivel + '\'' +
                ", hora=" + hora +
                ", fecha=" + fecha +
                '}';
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

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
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

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
}
