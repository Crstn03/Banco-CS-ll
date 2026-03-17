package com.banco.banco.Domain.Repository;

import java.util.List;
import java.util.Optional;

import com.banco.banco.Domain.Entities.ClientePersonaNatural;

public interface ClientePersonaNaturalRepository {

    ClientePersonaNatural guardar(ClientePersonaNatural cliente);

    Optional<ClientePersonaNatural> buscarPorId(String idCliente);

    Optional<ClientePersonaNatural> buscarPorIdentificacion(String identificacion);

    List<ClientePersonaNatural> listarTodos();

    void eliminar(String idCliente);
}
