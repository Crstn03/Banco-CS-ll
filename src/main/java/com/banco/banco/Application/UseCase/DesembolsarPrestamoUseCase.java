package com.banco.banco.Application.UseCase;

import com.banco.banco.Domain.Entities.Prestamo;
import com.banco.banco.Domain.Repository.PrestamoRepository;

public class DesembolsarPrestamoUseCase {

    private final PrestamoRepository prestamoRepository;

    public DesembolsarPrestamoUseCase(PrestamoRepository prestamoRepository) {
        this.prestamoRepository = prestamoRepository;
    }

    public void ejecutar(Long idPrestamo) {

        Prestamo prestamo = prestamoRepository
                .buscarPorId(idPrestamo)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado"));

        prestamo.desembolsar();

        prestamoRepository.guardar(prestamo);
    }
}
