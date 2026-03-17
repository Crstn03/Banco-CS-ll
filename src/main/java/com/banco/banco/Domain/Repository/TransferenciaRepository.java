package com.banco.banco.Domain.Repository;

import java.util.List;
import java.util.Optional;

import com.banco.banco.Domain.Entities.Transferencia;

public interface TransferenciaRepository {

    Transferencia guardar(Transferencia transferencia);

    Optional<Transferencia> buscarPorId(Long idTransferencia);

    List<Transferencia> buscarPorCuenta(String numeroCuenta);

    List<Transferencia> listarTodas();
}
