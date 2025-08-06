package com.santiago.prueba_tecnica.dtos;

import com.santiago.prueba_tecnica.schemas.Tarea;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioRequestDto {
    private String nombre;
    private String apellido;
    private Boolean is_admin;
    private String user_name;
    private String contrasena;
}
