package com.banco.banco.Application.UseCase;

import com.banco.banco.Domain.Entities.CuentaBancaria;
import com.banco.banco.Domain.Repository.CuentaBancariaRepository;

public class CrearCuentaUseCase {

    private final CuentaBancariaRepository cuentaRepository;

    public CrearCuentaUseCase(CuentaBancariaRepository cuentaRepository) {
        this.cuentaRepository = cuentaRepository;
    }

    public CuentaBancaria ejecutar(CuentaBancaria cuenta) {

        if (!cuenta.estaActiva()) {
            throw new IllegalStateException("La cuenta debe crearse activa");
        }

        return cuentaRepository.guardar(cuenta);
    }
}
