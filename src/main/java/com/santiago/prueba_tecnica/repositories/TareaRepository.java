package com.santiago.prueba_tecnica.repositories;

import com.santiago.prueba_tecnica.schemas.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TareaRepository extends JpaRepository<Tarea, Integer> {
}
