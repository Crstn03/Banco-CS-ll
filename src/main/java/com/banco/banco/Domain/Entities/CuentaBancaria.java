package com.banco.banco.Domain.Entities;

import java.math.BigDecimal;

public class CuentaBancaria {

    private String numeroCuenta;
    private String tipoCuenta;
    private String idTitular;
    private BigDecimal saldoActual;
    private String moneda;
    private String estadoCuenta;

    public CuentaBancaria(String numeroCuenta, String tipoCuenta,
                          String idTitular, BigDecimal saldoActual,
                          String moneda, String estadoCuenta) {

        this.numeroCuenta = numeroCuenta;
        this.tipoCuenta = tipoCuenta;
        this.idTitular = idTitular;
        this.saldoActual = saldoActual;
        this.moneda = moneda;
        this.estadoCuenta = estadoCuenta;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public BigDecimal getSaldoActual() {
        return saldoActual;
    }

    public void depositar(BigDecimal monto) {
        if (monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que cero");
        }
        saldoActual = saldoActual.add(monto);
    }

    public void retirar(BigDecimal monto) {
        if (saldoActual.compareTo(monto) < 0) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }
        saldoActual = saldoActual.subtract(monto);
    }

    public boolean estaActiva() {
        return "ACTIVA".equalsIgnoreCase(estadoCuenta);
    }
}