package com.banco.banco.Domain.Repository;

import java.util.List;
import java.util.Optional;

import com.banco.banco.Domain.Entities.ClienteEmpresa;

public interface ClienteEmpresaRepository {

    ClienteEmpresa guardar(ClienteEmpresa empresa);

    Optional<ClienteEmpresa> buscarPorId(String idEmpresa);

    Optional<ClienteEmpresa> buscarPorNit(String nit);

    List<ClienteEmpresa> listarTodos();

    void eliminar(String idEmpresa);
}
