package com.santiago.prueba_tecnica.services;

import com.santiago.prueba_tecnica.dtos.TareaRequestDto;
import com.santiago.prueba_tecnica.dtos.TareaResponseDto;
import com.santiago.prueba_tecnica.schemas.Tarea;

import java.util.List;

public interface TareaService {
    Tarea save(Tarea tarea);
    List<Tarea> findAll();
    Tarea findById(Integer id);
    void deleteById(Integer id);
    Tarea update(Tarea tarea, Integer idTarea);
    TareaResponseDto update(TareaRequestDto tareaRequest, Integer idTarea);
    TareaResponseDto crearTarea(TareaRequestDto tareaRequest, Integer idUsuario);
    TareaResponseDto findTareaById(Integer id);
    List<TareaResponseDto> findAllTareas();
}
