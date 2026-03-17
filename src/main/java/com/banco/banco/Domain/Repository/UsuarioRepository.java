package com.banco.banco.Domain.Repository;

import java.util.List;
import java.util.Optional;

import com.banco.banco.Domain.Entities.Usuario;

public interface UsuarioRepository {

    Usuario guardar(Usuario usuario);

    Optional<Usuario> buscarPorId(Long idUsuario);

    Optional<Usuario> buscarPorIdentificacion(String identificacion);

    List<Usuario> listarTodos();

    void eliminar(Long idUsuario);
}
