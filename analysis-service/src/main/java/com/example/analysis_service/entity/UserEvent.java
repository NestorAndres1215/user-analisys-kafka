package com.example.analysis_service.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "user_events")
public class UserEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userId;      // ID que viene del producer
    private String username;
    private String genero;
    private String pais;
    private Integer edad;
    private String rol;
    private String estado;      // estado del usuario (activo/inactivo, etc.)
    private Boolean verificado;
    private LocalDate fechaRegistro;


    private LocalDate fechaNacimiento;

    @Override
    public String toString() {
        return "UserEvent{" +
                "id=" + id +
                ", userId='" + userId + '\'' +
                ", username='" + username + '\'' +
                ", genero='" + genero + '\'' +
                ", pais='" + pais + '\'' +
                ", edad=" + edad +
                ", rol='" + rol + '\'' +
                ", estado='" + estado + '\'' +
                ", verificado=" + verificado +
                ", fechaRegistro=" + fechaRegistro +
                ", fechaNacimiento=" + fechaNacimiento +
                '}';
    }

    public UserEvent() {}

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }

    public Integer getEdad() { return edad; }
    public void setEdad(Integer edad) { this.edad = edad; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Boolean getVerificado() { return verificado; }
    public void setVerificado(Boolean verificado) { this.verificado = verificado; }

    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }
}