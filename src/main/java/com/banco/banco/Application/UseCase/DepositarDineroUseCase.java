package com.banco.banco.Application.UseCase;

import java.math.BigDecimal;

import com.banco.banco.Domain.Entities.CuentaBancaria;
import com.banco.banco.Domain.Repository.CuentaBancariaRepository;

public class DepositarDineroUseCase {

    private final CuentaBancariaRepository cuentaRepository;

    public DepositarDineroUseCase(CuentaBancariaRepository cuentaRepository) {
        this.cuentaRepository = cuentaRepository;
    }

    public void ejecutar(String numeroCuenta, BigDecimal monto) {

        CuentaBancaria cuenta = cuentaRepository
                .buscarPorNumeroCuenta(numeroCuenta)
                .orElseThrow(() -> new RuntimeException("Cuenta no encontrada"));

        cuenta.depositar(monto);

        cuentaRepository.guardar(cuenta);
    }
}
