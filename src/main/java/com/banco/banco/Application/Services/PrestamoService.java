package com.banco.banco.Application.Services;

import java.math.BigDecimal;

import com.banco.banco.Domain.Entities.Prestamo;
import com.banco.banco.Domain.Repository.PrestamoRepository;

public class PrestamoService {

    private final PrestamoRepository prestamoRepository;

    public PrestamoService(PrestamoRepository prestamoRepository) {
        this.prestamoRepository = prestamoRepository;
    }

    public void aprobarPrestamo(Long idPrestamo, BigDecimal montoAprobado) {

        Prestamo prestamo = prestamoRepository
                .buscarPorId(idPrestamo)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado"));

        prestamo.aprobarPrestamo(montoAprobado);

        prestamoRepository.guardar(prestamo);
    }

    public void desembolsarPrestamo(Long idPrestamo) {

        Prestamo prestamo = prestamoRepository
                .buscarPorId(idPrestamo)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado"));

        prestamo.desembolsar();

        prestamoRepository.guardar(prestamo);
    }
}
