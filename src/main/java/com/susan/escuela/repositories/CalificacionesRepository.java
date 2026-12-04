package com.susan.escuela.repositories;

import com.susan.escuela.entities.Calificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CalificacionesRepository extends JpaRepository<Calificacion, Long> {

    boolean existsByInscripcion_Id(Long id);

    boolean existsByInscripcion_IdAndIdNot(
            Long idInscripcion,
            Long id
    );
}