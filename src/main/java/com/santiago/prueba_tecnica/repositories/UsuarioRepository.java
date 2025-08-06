package com.santiago.prueba_tecnica.repositories;

import com.santiago.prueba_tecnica.schemas.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
}
