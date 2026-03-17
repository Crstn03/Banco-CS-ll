package com.banco.banco.Domain.Repository;

import java.util.List;
import java.util.Optional;

import com.banco.banco.Domain.Entities.Prestamo;

public interface PrestamoRepository {

    Prestamo guardar(Prestamo prestamo);

    Optional<Prestamo> buscarPorId(Long idPrestamo);

    List<Prestamo> buscarPorCliente(String idCliente);

    List<Prestamo> listarTodos();

    void eliminar(Long idPrestamo);
}
