package com.banco.banco.Domain.Entities;

public class ClienteEmpresa {

    private String idEmpresa;
    private String razonSocial;
    private String nit;
    private String correoCorporativo;
    private String telefono;
    private String direccion;
    private String representanteLegal;

    public ClienteEmpresa(String idEmpresa, String razonSocial, String nit,
                          String correoCorporativo, String telefono,
                          String direccion, String representanteLegal) {

        this.idEmpresa = idEmpresa;
        this.razonSocial = razonSocial;
        this.nit = nit;
        this.correoCorporativo = correoCorporativo;
        this.telefono = telefono;
        this.direccion = direccion;
        this.representanteLegal = representanteLegal;
    }

    public String getIdEmpresa() {
        return idEmpresa;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public String getNit() {
        return nit;
    }

    public String getCorreoCorporativo() {
        return correoCorporativo;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getRepresentanteLegal() {
        return representanteLegal;
    }
}
