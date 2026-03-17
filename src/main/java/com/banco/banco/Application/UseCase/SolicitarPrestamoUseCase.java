package com.banco.banco.Application.UseCase;

import com.banco.banco.Domain.Entities.Prestamo;
import com.banco.banco.Domain.Repository.PrestamoRepository;

public class SolicitarPrestamoUseCase {

    private final PrestamoRepository prestamoRepository;

    public SolicitarPrestamoUseCase(PrestamoRepository prestamoRepository) {
        this.prestamoRepository = prestamoRepository;
    }

    public Prestamo ejecutar(Prestamo prestamo) {

        return prestamoRepository.guardar(prestamo);
    }
}
