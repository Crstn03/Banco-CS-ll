package com.banco.banco.Domain.Services;

import java.math.BigDecimal;

public class TransferenciaService {

    public void transferir(String cuentaOrigen, String cuentaDestino, BigDecimal monto) {

        if (cuentaOrigen.equals(cuentaDestino)) {
            throw new IllegalArgumentException("Las cuentas no pueden ser iguales");
        }

        if (monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor a cero");
        }

        // Aquí normalmente iría la lógica:
        // - buscar cuentas
        // - retirar dinero
        // - depositar dinero
        // - guardar transferencia

        System.out.println("Transferencia realizada de " + cuentaOrigen +
                           " a " + cuentaDestino +
                           " por " + monto);
    }
}