package com.santiago.prueba_tecnica.controllers;

import com.santiago.prueba_tecnica.dtos.UsuarioRequestDto;
import com.santiago.prueba_tecnica.dtos.UsuarioResponseDto;
import com.santiago.prueba_tecnica.schemas.Usuario;
import com.santiago.prueba_tecnica.services.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@Tag(name = "Usuarios", description = "Endpoints para la gestión de los usuarios")
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    };

    @Operation(summary = "Crea un nuevo usuario", description = "Recibe un schema de usuario y lo guarda en la base de datos.")
    @ApiResponse(responseCode = "201", description = "Usuario creado exitosamente.")
    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos.")
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public UsuarioResponseDto crearUsuario(@RequestBody UsuarioRequestDto usuarioRequest){
        return usuarioService.crearUsuario(usuarioRequest);
    };

    @GetMapping
    public List<UsuarioResponseDto> findAllUsuarios(){
        return usuarioService.findAllUsuarios();
    }

    @GetMapping("/{id}")
    public UsuarioResponseDto findUsuarioById(@PathVariable Integer id){
        return usuarioService.findUsuarioById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Integer id){
        usuarioService.deleteById(id);
    }

    @PutMapping("/{idUsuario}")
    public UsuarioResponseDto update(@RequestBody UsuarioRequestDto usuarioRequest,@PathVariable Integer idUsuario){
        return usuarioService.update(usuarioRequest, idUsuario);
    }
}
