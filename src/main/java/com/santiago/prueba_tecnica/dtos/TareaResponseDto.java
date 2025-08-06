package com.santiago.prueba_tecnica.dtos;

import com.santiago.prueba_tecnica.schemas.Usuario;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TareaResponseDto {
    private String titulo;
    private String descripcion;
    private LocalDate fecha_de_vencimiento;
    private String user_name;
}
