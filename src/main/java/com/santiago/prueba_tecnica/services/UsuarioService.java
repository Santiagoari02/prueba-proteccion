package com.santiago.prueba_tecnica.services;

import com.santiago.prueba_tecnica.dtos.UsuarioRequestDto;
import com.santiago.prueba_tecnica.dtos.UsuarioResponseDto;
import com.santiago.prueba_tecnica.schemas.Usuario;

import java.util.List;

public interface UsuarioService {
    Usuario save(Usuario usuario);
    List<Usuario> findAll();
    Usuario findById(Integer id);
    void deleteById(Integer id);
    UsuarioResponseDto update(UsuarioRequestDto usuarioRequest, Integer idUsuario);
    UsuarioResponseDto crearUsuario(UsuarioRequestDto usuarioRequest);
    UsuarioResponseDto findUsuarioById(Integer id);
    List<UsuarioResponseDto> findAllUsuarios();
}
