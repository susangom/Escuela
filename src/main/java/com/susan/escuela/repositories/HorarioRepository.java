
package com.susan.escuela.repositories;

import com.susan.escuela.entities.Horario;
import com.susan.escuela.enums.DiaSemana;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HorarioRepository extends JpaRepository<Horario, Long> {

    boolean existsByGrupo_IdAndDiaSemanaAndHoraInicioLessThanAndHoraFinGreaterThan(
            Long idGrupo,
            DiaSemana diaSemana,
            String horaFin,
            String horaInicio
    );

    boolean existsByGrupo_IdAndDiaSemanaAndHoraInicioLessThanAndHoraFinGreaterThanAndIdNot(
            Long idGrupo,
            DiaSemana diaSemana,
            String horaFin,
            String horaInicio,
            Long id
    );

    boolean existsByGrupo_Aula_IdAndGrupo_PeriodoAndDiaSemanaAndHoraInicioLessThanAndHoraFinGreaterThan(
            Long idAula,
            String periodo,
            DiaSemana diaSemana,
            String horaFin,
            String horaInicio
    );

    boolean existsByGrupo_Aula_IdAndGrupo_PeriodoAndDiaSemanaAndHoraInicioLessThanAndHoraFinGreaterThanAndIdNot(
            Long idAula,
            String periodo,
            DiaSemana diaSemana,
            String horaFin,
            String horaInicio,
            Long id
    );
}
