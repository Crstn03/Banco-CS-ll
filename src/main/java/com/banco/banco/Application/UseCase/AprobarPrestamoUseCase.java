package com.banco.banco.Application.UseCase;

import java.math.BigDecimal;

import com.banco.banco.Domain.Entities.Prestamo;
import com.banco.banco.Domain.Repository.PrestamoRepository;

public class AprobarPrestamoUseCase {

    private final PrestamoRepository prestamoRepository;

    public AprobarPrestamoUseCase(PrestamoRepository prestamoRepository) {
        this.prestamoRepository = prestamoRepository;
    }

    public void ejecutar(Long idPrestamo, BigDecimal montoAprobado) {

        Prestamo prestamo = prestamoRepository
                .buscarPorId(idPrestamo)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado"));

        prestamo.aprobarPrestamo(montoAprobado);

        prestamoRepository.guardar(prestamo);
    }
}
