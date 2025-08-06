package com.santiago.prueba_tecnica.schemas;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Null;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.modelmapper.internal.bytebuddy.implementation.bind.MethodDelegationBinder;
import org.springframework.data.annotation.ReadOnlyProperty;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "usuario")
@Schema(description = "Schema para la tabla usuario.")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "El ID del usuario, generado automáticamente", example = "1", readOnly = true)
    private Integer id_usuario;
    @Schema(description = "El nombre del usuario", example = "Santiago", requiredMode = Schema.RequiredMode.REQUIRED)
    private String nombre;
    @Schema(description = "El apellido del usuario", example = "Ariza", requiredMode = Schema.RequiredMode.REQUIRED)
    private String apellido;
    @Schema(description = "El rol del usuario en la aplicación", example = "Admin", requiredMode = Schema.RequiredMode.REQUIRED)
    private Boolean is_admin;
    @Column(name = "user_name", unique = true, length = 20, nullable = false)
    @Schema(description = "El nombre de usuario del usuario en la aplicación", example = "santiago02", requiredMode = Schema.RequiredMode.REQUIRED)
    private String user_name;
    @Schema(description = "La contraseña del usuario en la aplicación", example = "User123+", requiredMode = Schema.RequiredMode.REQUIRED)
    private String contrasena;
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Tarea> tareas;
}
