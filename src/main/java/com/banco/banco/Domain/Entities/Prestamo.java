package com.banco.banco.Domain.Entities;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Prestamo {

    private Long idPrestamo;
    private String tipoPrestamo;
    private String idClienteSolicitante;
    private BigDecimal montoSolicitado;
    private BigDecimal montoAprobado;
    private BigDecimal tasaInteres;
    private int plazoMeses;
    private String estadoPrestamo;
    private LocalDate fechaAprobacion;
    private LocalDate fechaDesembolso;

    public Prestamo(Long idPrestamo, String tipoPrestamo, String idClienteSolicitante,
                    BigDecimal montoSolicitado, BigDecimal tasaInteres, int plazoMeses) {

        this.idPrestamo = idPrestamo;
        this.tipoPrestamo = tipoPrestamo;
        this.idClienteSolicitante = idClienteSolicitante;
        this.montoSolicitado = montoSolicitado;
        this.tasaInteres = tasaInteres;
        this.plazoMeses = plazoMeses;
        this.estadoPrestamo = "EN_ESTUDIO";
    }

    public void aprobarPrestamo(BigDecimal montoAprobado) {
        this.montoAprobado = montoAprobado;
        this.estadoPrestamo = "APROBADO";
        this.fechaAprobacion = LocalDate.now();
    }

    public void rechazarPrestamo() {
        this.estadoPrestamo = "RECHAZADO";
    }

    public void desembolsar() {
        if (!"APROBADO".equals(estadoPrestamo)) {
            throw new IllegalStateException("Solo préstamos aprobados pueden desembolsarse");
        }
        this.estadoPrestamo = "DESEMBOLSADO";
        this.fechaDesembolso = LocalDate.now();
    }
}