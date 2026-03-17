package com.banco.banco.Domain.Repository;

import java.util.List;
import java.util.Optional;

import com.banco.banco.Domain.Entities.CuentaBancaria;

public interface CuentaBancariaRepository {

    CuentaBancaria guardar(CuentaBancaria cuenta);

    Optional<CuentaBancaria> buscarPorNumeroCuenta(String numeroCuenta);

    List<CuentaBancaria> buscarPorTitular(String idTitular);

    List<CuentaBancaria> listarTodas();

    void eliminar(String numeroCuenta);
}
