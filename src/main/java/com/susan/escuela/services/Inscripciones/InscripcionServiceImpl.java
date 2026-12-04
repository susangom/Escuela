package com.susan.escuela.services.Inscripcion;

import com.susan.escuela.dto.Inscripcion.InscripcionRequest;
import com.susan.escuela.dto.Inscripcion.InscripcionResponse;
import com.susan.escuela.entities.Alumno;
import com.susan.escuela.entities.Grupo;
import com.susan.escuela.entities.Inscripcion;
import com.susan.escuela.exceptions.ConflictoException;
import com.susan.escuela.exceptions.EntidadRelacionadaException;
import com.susan.escuela.mappers.InscripcionMapper;
import com.susan.escuela.repositories.AlumnoRepository;
import com.susan.escuela.repositories.GrupoRepository;
import com.susan.escuela.repositories.InscripcionRepository;
import com.susan.escuela.services.Inscripciones.InscripcionService;
import com.susan.escuela.utils.ServiceUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class InscripcionServiceImpl implements InscripcionService {

    private final InscripcionRepository inscripcionRepository;
    private final AlumnoRepository alumnoRepository;
    private final GrupoRepository grupoRepository;
    private final InscripcionMapper inscripcionMapper;

    @Override
    @Transactional(readOnly = true)
    public List<InscripcionResponse> listar() {

        return inscripcionRepository.findAll()
                .stream()
                .map(inscripcionMapper::entidadAResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public InscripcionResponse obtenerPorId(Long id) {

        Inscripcion inscripcion = ServiceUtils.obtenerEntidadOExcepcion(
                inscripcionRepository,
                id,
                Inscripcion.class
        );

        return inscripcionMapper.entidadAResponse(inscripcion);
    }

    @Override
    public InscripcionResponse registrar(InscripcionRequest request) {

        Alumno alumno = ServiceUtils.obtenerEntidadOExcepcion(
                alumnoRepository,
                request.idAlumno(),
                Alumno.class
        );

        Grupo grupo = ServiceUtils.obtenerEntidadOExcepcion(
                grupoRepository,
                request.idGrupo(),
                Grupo.class
        );

        validarInscripcionDuplicadaRegistro(request);

        Inscripcion inscripcion = Inscripcion.crear(alumno, grupo);

        Inscripcion inscripcionGuardada =
                inscripcionRepository.saveAndFlush(inscripcion);

        log.info("Inscripción registrada con ID: {}",
                inscripcionGuardada.getId());

        return inscripcionMapper.entidadAResponse(inscripcionGuardada);
    }

    @Override
    public InscripcionResponse actualizar(InscripcionRequest request, Long id) {

        Inscripcion inscripcion = ServiceUtils.obtenerEntidadOExcepcion(
                inscripcionRepository,
                id,
                Inscripcion.class
        );

        Alumno alumno = ServiceUtils.obtenerEntidadOExcepcion(
                alumnoRepository,
                request.idAlumno(),
                Alumno.class
        );

        Grupo grupo = ServiceUtils.obtenerEntidadOExcepcion(
                grupoRepository,
                request.idGrupo(),
                Grupo.class
        );

        validarInscripcionDuplicadaActualizacion(request, id);

        inscripcion.actualizar(alumno, grupo);

        Inscripcion inscripcionActualizada =
                inscripcionRepository.saveAndFlush(inscripcion);

        log.info("Inscripción actualizada con ID: {}", id);

        return inscripcionMapper.entidadAResponse(inscripcionActualizada);
    }

    @Override
    public void eliminar(Long id) {

        Inscripcion inscripcion = ServiceUtils.obtenerEntidadOExcepcion(
                inscripcionRepository,
                id,
                Inscripcion.class
        );

        boolean tieneCalificacion =
                inscripcionRepository.existsByIdAndCalificacionIsNotNull(id);

        if (tieneCalificacion) {
            throw new EntidadRelacionadaException(
                    "No se puede eliminar la inscripción porque tiene una calificación asociada"
            );
        }

        inscripcionRepository.delete(inscripcion);

        log.info("Inscripción eliminada con ID: {}", id);
    }

    private void validarInscripcionDuplicadaRegistro(
            InscripcionRequest request) {

        boolean existe = inscripcionRepository.existsByAlumno_IdAndGrupo_Id(
                request.idAlumno(),
                request.idGrupo()
        );

        if (existe) {
            throw new ConflictoException(
                    "El alumno ya está inscrito en este grupo"
            );
        }
    }

    private void validarInscripcionDuplicadaActualizacion(
            InscripcionRequest request,
            Long id) {

        boolean existe =
                inscripcionRepository.existsByAlumno_IdAndGrupo_IdAndIdNot(
                        request.idAlumno(),
                        request.idGrupo(),
                        id
                );

        if (existe) {
            throw new ConflictoException(
                    "El alumno ya está inscrito en este grupo"
            );
        }
    }
}