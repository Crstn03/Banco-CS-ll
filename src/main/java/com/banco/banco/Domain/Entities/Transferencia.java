package com.banco.banco.Domain.Entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transferencia {

    private Long idTransferencia;
    private String cuentaOrigen;
    private String cuentaDestino;
    private BigDecimal monto;
    private LocalDateTime fechaCreacion;
    private String estadoTransferencia;

    public Transferencia(Long idTransferencia, String cuentaOrigen,
                         String cuentaDestino, BigDecimal monto) {

        if (monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor a cero");
        }

        this.idTransferencia = idTransferencia;
        this.cuentaOrigen = cuentaOrigen;
        this.cuentaDestino = cuentaDestino;
        this.monto = monto;
        this.fechaCreacion = LocalDateTime.now();
        this.estadoTransferencia = "PENDIENTE";
    }

    public void marcarComoEjecutada() {
        this.estadoTransferencia = "EJECUTADA";
    }

    public void rechazar() {
        this.estadoTransferencia = "RECHAZADA";
    }
}
