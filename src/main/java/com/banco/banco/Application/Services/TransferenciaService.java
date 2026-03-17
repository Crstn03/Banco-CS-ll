package com.banco.banco.Application.Services;

import java.math.BigDecimal;

import com.banco.banco.Domain.Entities.CuentaBancaria;
import com.banco.banco.Domain.Entities.Transferencia;
import com.banco.banco.Domain.Repository.CuentaBancariaRepository;
import com.banco.banco.Domain.Repository.TransferenciaRepository;

public class TransferenciaService {

    private final CuentaBancariaRepository cuentaRepository;
    private final TransferenciaRepository transferenciaRepository;

    public TransferenciaService(CuentaBancariaRepository cuentaRepository,
                                TransferenciaRepository transferenciaRepository) {
        this.cuentaRepository = cuentaRepository;
        this.transferenciaRepository = transferenciaRepository;
    }

    public void transferir(String origen, String destino, BigDecimal monto) {

        CuentaBancaria cuentaOrigen = cuentaRepository
                .buscarPorNumeroCuenta(origen)
                .orElseThrow(() -> new RuntimeException("Cuenta origen no encontrada"));

        CuentaBancaria cuentaDestino = cuentaRepository
                .buscarPorNumeroCuenta(destino)
                .orElseThrow(() -> new RuntimeException("Cuenta destino no encontrada"));

        cuentaOrigen.retirar(monto);
        cuentaDestino.depositar(monto);

        cuentaRepository.guardar(cuentaOrigen);
        cuentaRepository.guardar(cuentaDestino);

        Transferencia transferencia =
                new Transferencia(null, origen, destino, monto);

        transferencia.marcarComoEjecutada();

        transferenciaRepository.guardar(transferencia);
    }
}
