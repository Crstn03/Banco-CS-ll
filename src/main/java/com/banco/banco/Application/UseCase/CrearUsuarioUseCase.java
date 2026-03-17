package com.banco.banco.Application.UseCase;

import com.banco.banco.Domain.Entities.Usuario;
import com.banco.banco.Domain.Repository.UsuarioRepository;

public class CrearUsuarioUseCase {

    private final UsuarioRepository usuarioRepository;

    public CrearUsuarioUseCase(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario ejecutar(Usuario usuario) {
        return usuarioRepository.guardar(usuario);
    }
}