package com.santiago.prueba_tecnica.schemas;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tarea")
@Schema(description = "Schema para la tabla tarea.")
public class Tarea {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "El ID del usuario, generado automáticamente", example = "1", readOnly = true)
    private Integer id_tarea;
    @Schema(description = "El título de la tarea", example = "Subir nuevos cambios a github", requiredMode = Schema.RequiredMode.REQUIRED)
    private String titulo;
    @Schema(description = "La descripción detallada de la tarea", example = "Subir cambios a github, solicitar el merge request y estar al pendiente de correcciones", requiredMode = Schema.RequiredMode.REQUIRED)
    private String descripcion;
    private LocalDate fecha_de_vencimiento;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;
}
