package com.santiago.prueba_tecnica.controllers;


import com.santiago.prueba_tecnica.dtos.TareaRequestDto;
import com.santiago.prueba_tecnica.dtos.TareaResponseDto;
import com.santiago.prueba_tecnica.schemas.Tarea;
import com.santiago.prueba_tecnica.services.TareaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tareas")
@Tag(name = "Tareas", description = "Endpoints para la gestión de las tareas")
public class TareaController {
    private final TareaService tareaService;

    public TareaController(TareaService tareaService){
        this.tareaService = tareaService;
    };

    @Operation(summary = "Crea una nueva tarea", description = "Recibe un schema de tarea y lo guarda en la base de datos, asociándolo a un usuario.")
    @ApiResponse(responseCode = "201", description = "Tarea creada exitosamente.")
    @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos.")
    @ApiResponse(responseCode = "404", description = "Usuario no encontrado.")
    @PostMapping("/{idUsuario}")
    @ResponseStatus(HttpStatus.CREATED)
    public TareaResponseDto save(@RequestBody TareaRequestDto tareaRequest, @Parameter(description = "El ID del usuario a asignar", example = "1") @PathVariable Integer idUsuario){
        return tareaService.crearTarea(tareaRequest, idUsuario);
    };

    @GetMapping
    public List<TareaResponseDto> findAllTareas(){
        return tareaService.findAllTareas();
    }

    @GetMapping("/{id}")
    public TareaResponseDto findTareaById(@PathVariable Integer id){
        return tareaService.findTareaById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Integer id){
        tareaService.deleteById(id);
    }

    @PutMapping("/{idTarea}")
    public TareaResponseDto update(@RequestBody TareaRequestDto tareaRequest, @PathVariable Integer idTarea){
        return tareaService.update(tareaRequest, idTarea);
    }
}
