package com.santiago.prueba_tecnica.services;

import com.santiago.prueba_tecnica.dtos.TareaRequestDto;
import com.santiago.prueba_tecnica.dtos.TareaResponseDto;
import com.santiago.prueba_tecnica.repositories.TareaRepository;
import com.santiago.prueba_tecnica.repositories.UsuarioRepository;
import com.santiago.prueba_tecnica.schemas.Tarea;
import com.santiago.prueba_tecnica.schemas.Usuario;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TareaServiceImpl implements TareaService{

    private final TareaRepository tareaRepository;
    private final UsuarioRepository usuarioRepository;
    private final ModelMapper modelMapper;

    public TareaServiceImpl(TareaRepository tareaRepository, UsuarioRepository usuarioRepository, ModelMapper modelMapper){
        this.tareaRepository = tareaRepository;
        this.usuarioRepository = usuarioRepository;
        this.modelMapper = modelMapper;
    };

    @Override
    public Tarea save(Tarea tarea) {
        return tareaRepository.save(tarea);
    }

    @Override
    public List<Tarea> findAll() {
        return tareaRepository.findAll();
    }

    @Override
    public Tarea findById(Integer id) {
        return tareaRepository.findById(id).get();
    }

    @Override
    public void deleteById(Integer id) {
        tareaRepository.deleteById(id);
    }

    @Override
    public Tarea update(Tarea tarea, Integer idTarea) {
        Tarea tareaDb = findById(idTarea);
        tareaDb.setTitulo(tarea.getTitulo());
        if (tarea.getTitulo() == null || tarea.getTitulo().isEmpty()) {
            throw new IllegalArgumentException("El título de la tarea no puede estar vacío.");
        }
        return tareaRepository.save(tareaDb);
    }

    @Override
    public TareaResponseDto update(TareaRequestDto tareaRequest, Integer idTarea) {
        Tarea tareaDb = findById(idTarea);
        tareaDb.setTitulo(tareaRequest.getTitulo());
        if (tareaRequest.getTitulo() == null || tareaRequest.getTitulo().isEmpty()) {
            throw new IllegalArgumentException("El título de la tarea no puede estar vacío.");
        }
        Tarea tareaEditada = tareaRepository.save(tareaDb);
        return modelMapper.map(tareaEditada, TareaResponseDto.class);
    }

    @Override
    public TareaResponseDto crearTarea(TareaRequestDto tareaRequest, Integer idUsuario){
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        Tarea nuevaTarea = modelMapper.map(tareaRequest, Tarea.class);
        nuevaTarea.setUsuario(usuario);
        Tarea tareaGuardada = tareaRepository.save(nuevaTarea);
        return modelMapper.map(tareaGuardada, TareaResponseDto.class);
    };

    @Override
    public List<TareaResponseDto> findAllTareas(){
        List<Tarea> tareas = tareaRepository.findAll();
        return tareas.stream()
                .map(tarea -> modelMapper.map(tarea, TareaResponseDto.class))
                .collect(Collectors.toList());
    };

    @Override
    public TareaResponseDto findTareaById(Integer id) {
        Tarea tarea = tareaRepository.findById(id).orElseThrow(() -> new RuntimeException("No existe la tarea."));
        return modelMapper.map(tarea, TareaResponseDto.class);
    }
}
