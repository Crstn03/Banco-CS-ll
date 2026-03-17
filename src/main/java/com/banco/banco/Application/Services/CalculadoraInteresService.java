package com.banco.banco.Application.Services;

import java.math.BigDecimal;

public class CalculadoraInteresService {

    public BigDecimal calcularInteres(BigDecimal monto, BigDecimal tasa) {
        return monto.multiply(tasa);
    }
}