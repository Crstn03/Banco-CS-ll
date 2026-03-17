package com.banco.banco.Application.Services;

import java.math.BigDecimal;

import com.banco.banco.Domain.Entities.CuentaBancaria;
import com.banco.banco.Domain.Repository.CuentaBancariaRepository;

public class CuentaBancariaService {

    private final CuentaBancariaRepository cuentaRepository;

    public CuentaBancariaService(CuentaBancariaRepository cuentaRepository) {
        this.cuentaRepository = cuentaRepository;
    }

    public void depositar(String numeroCuenta, BigDecimal monto) {

        CuentaBancaria cuenta = cuentaRepository
                .buscarPorNumeroCuenta(numeroCuenta)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));

        cuenta.depositar(monto);

        cuentaRepository.guardar(cuenta);
    }

    public void retirar(String numeroCuenta, BigDecimal monto) {

        CuentaBancaria cuenta = cuentaRepository
                .buscarPorNumeroCuenta(numeroCuenta)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));

        cuenta.retirar(monto);

        cuentaRepository.guardar(cuenta);
    }
}