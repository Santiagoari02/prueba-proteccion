package com.santiago.prueba_tecnica.services;

import com.santiago.prueba_tecnica.repositories.TareaRepository;
import com.santiago.prueba_tecnica.schemas.Tarea;
import com.santiago.prueba_tecnica.schemas.Usuario;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class TareaServiceImplTest {

    @Mock
    private TareaRepository tareaRepository;

    @InjectMocks
    private TareaServiceImpl tareaService;

    @Test
    void testGetTareaById_Success() {
        Usuario usuario = new Usuario();
        usuario.setId_usuario(1);

        Tarea tarea = new Tarea();
        tarea.setId_tarea(1);
        tarea.setTitulo("Diligencias");
        tarea.setUsuario(usuario);

        when(tareaRepository.findById(1)).thenReturn(Optional.of(tarea));

        Tarea result = tareaService.findById(1);

        assertEquals("Diligencias", result.getTitulo());
        assertEquals(1, result.getId_tarea());
    }

    @Test
    void testGetLibroById_NotFound() {
        when(tareaRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> tareaService.findById(99));
    }
}