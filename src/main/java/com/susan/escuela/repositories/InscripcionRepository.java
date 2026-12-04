package com.susan.escuela.repositories;

import com.susan.escuela.entities.Inscripcion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {

    // Validar si un alumno tiene inscripciones
    boolean existsByAlumnoId(Long idAlumno);

    boolean existsByAlumno_IdAndGrupo_Id(Long idAlumno, Long idGrupo);

    boolean existsByAlumno_IdAndGrupo_IdAndIdNot(
            Long idAlumno,
            Long idGrupo,
            Long id
    );

    boolean existsByIdAndCalificacionIsNotNull(Long id);
}