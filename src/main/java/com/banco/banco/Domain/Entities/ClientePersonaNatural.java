package com.banco.banco.Domain.Entities;

import java.time.LocalDate;

public class ClientePersonaNatural {

    private String idCliente;
    private String nombreCompleto;
    private String numeroIdentificacion;
    private String correoElectronico;
    private String telefono;
    private LocalDate fechaNacimiento;
    private String direccion;

    public ClientePersonaNatural(String idCliente, String nombreCompleto,
                                 String numeroIdentificacion, String correoElectronico,
                                 String telefono, LocalDate fechaNacimiento,
                                 String direccion) {

        this.idCliente = idCliente;
        this.nombreCompleto = nombreCompleto;
        this.numeroIdentificacion = numeroIdentificacion;
        this.correoElectronico = correoElectronico;
        this.telefono = telefono;
        this.fechaNacimiento = fechaNacimiento;
        this.direccion = direccion;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getNumeroIdentificacion() {
        return numeroIdentificacion;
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

    public boolean esMayorDeEdad() {
        return fechaNacimiento.plusYears(18).isBefore(LocalDate.now());
    }
}