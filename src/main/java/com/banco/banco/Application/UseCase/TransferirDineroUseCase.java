package com.banco.banco.Application.UseCase;

import java.math.BigDecimal;

import com.banco.banco.Domain.Services.TransferenciaService;

public class TransferirDineroUseCase {

    private final TransferenciaService transferenciaService;

    public TransferirDineroUseCase(TransferenciaService transferenciaService) {
        this.transferenciaService = transferenciaService;
    }

    public void ejecutar(String cuentaOrigen, String cuentaDestino, BigDecimal monto) {

        transferenciaService.transferir(cuentaOrigen, cuentaDestino, monto);
    }
}
