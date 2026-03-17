package com.banco.banco.Domain.Entities;

import java.time.LocalDate;

public class Usuario {

    private Long idUsuario;
    private String nombreCompleto;
    private String identificacion;
    private String correoElectronico;
    private String telefono;
    private LocalDate fechaNacimiento;
    private String direccion;
    private String rolSistema;
    private String estadoUsuario;

    public Usuario(Long idUsuario, String nombreCompleto, String identificacion,
                   String correoElectronico, String telefono,
                   LocalDate fechaNacimiento, String direccion,
                   String rolSistema, String estadoUsuario) {

        this.idUsuario = idUsuario;
        this.nombreCompleto = nombreCompleto;
        this.identificacion = identificacion;
        this.correoElectronico = correoElectronico;
        this.telefono = telefono;
        this.fechaNacimiento = fechaNacimiento;
        this.direccion = direccion;
        this.rolSistema = rolSistema;
        this.estadoUsuario = estadoUsuario;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public String getTelefono() {
        return telefono;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getRolSistema() {
        return rolSistema;
    }

    public String getEstadoUsuario() {
        return estadoUsuario;
    }

    public boolean estaActivo() {
        return "ACTIVO".equalsIgnoreCase(estadoUsuario);
    }
}