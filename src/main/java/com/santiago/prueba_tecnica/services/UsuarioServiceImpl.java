package com.santiago.prueba_tecnica.services;

import com.santiago.prueba_tecnica.dtos.UsuarioRequestDto;
import com.santiago.prueba_tecnica.dtos.UsuarioResponseDto;
import com.santiago.prueba_tecnica.repositories.UsuarioRepository;
import com.santiago.prueba_tecnica.schemas.Usuario;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioServiceImpl implements UsuarioService{

    private final UsuarioRepository usuarioRepository;
    private final ModelMapper modelMapper;

    public UsuarioServiceImpl(UsuarioRepository usuarioRepository, ModelMapper modelMapper){
        this.usuarioRepository = usuarioRepository;
        this.modelMapper = modelMapper;
    };

    @Override
    public Usuario save(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    @Override
    public List<Usuario> findAll() {
        return usuarioRepository.findAll();
    }

    @Override
    public Usuario findById(Integer id) {
        return usuarioRepository.findById(id).get();
    }

    @Override
    public void deleteById(Integer id) {
        usuarioRepository.deleteById(id);
    }

    @Override
    public UsuarioResponseDto update(UsuarioRequestDto usuarioRequest, Integer idUsuario) {
        Usuario usuarioDb = findById(idUsuario);
        usuarioDb.setNombre(usuarioRequest.getNombre());
        if (usuarioRequest.getNombre() == null || usuarioRequest.getNombre().isEmpty()) {
            throw new IllegalArgumentException("El nombre del usuario no puede estar vacío.");
        }
        Usuario usuarioEditado = usuarioRepository.save(usuarioDb);
        return modelMapper.map(usuarioEditado, UsuarioResponseDto.class);
    }

    @Override
    public UsuarioResponseDto crearUsuario(UsuarioRequestDto usuarioRequest){
        Usuario nuevoUsuario = modelMapper.map(usuarioRequest, Usuario.class);
        return modelMapper.map(nuevoUsuario, UsuarioResponseDto.class);
    };

    @Override
    public List<UsuarioResponseDto> findAllUsuarios(){
        List<Usuario> usuarios = usuarioRepository.findAll();
        return usuarios.stream()
                .map(usuario -> modelMapper.map(usuario, UsuarioResponseDto.class))
                .collect(Collectors.toList());
    };

    @Override
    public UsuarioResponseDto findUsuarioById(Integer id) {
        Usuario usuario = usuarioRepository.findById(id).orElseThrow(() -> new RuntimeException("No existe el usuario."));
        return modelMapper.map(usuario, UsuarioResponseDto.class);
    }

}
