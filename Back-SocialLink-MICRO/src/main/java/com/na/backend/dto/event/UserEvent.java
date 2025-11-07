package com.na.backend.dto.event;

import java.time.LocalDate;


public class UserEvent {
    private String eventType; // Ejemplo: USER_REGISTERED, USER_UPDATED
    private String userId;
    private String username;
    private String genero;
    private String pais;
    private String rol;
    private int edad;
    private boolean verificado;
    private String estado; // ACTIVO, INACTIVO, BLOQUEADO
    private LocalDate fechaNacimiento;
    private LocalDate fechaRegistro;

    @Override
    public String toString() {
        return "UserEvent{" +
                "eventType='" + eventType + '\'' +
                ", userId='" + userId + '\'' +
                ", username='" + username + '\'' +
                ", genero='" + genero + '\'' +
                ", pais='" + pais + '\'' +
                ", rol='" + rol + '\'' +
                ", edad=" + edad +
                ", verificado=" + verificado +
                ", estado='" + estado + '\'' +
                ", fechaNacimiento=" + fechaNacimiento +
                ", timestamp=" + fechaRegistro +
                '}';
    }

    public UserEvent(String eventType, String userId, String username, String genero, String pais, String rol, boolean verificado, String estado, LocalDate fechaNacimiento, LocalDate fechaRegistro) {
        this.eventType = eventType;
        this.userId = userId;
        this.username = username;
        this.genero = genero;
        this.pais = pais;
        this.rol = rol;
        this.verificado = verificado;
        this.estado = estado;
        this.fechaNacimiento = fechaNacimiento;
        this.fechaRegistro = fechaRegistro;
    }

    public UserEvent() {
    }

    public String getRol() {
        return rol;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public boolean isVerificado() {
        return verificado;
    }

    public void setVerificado(boolean verificado) {
        this.verificado = verificado;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}
