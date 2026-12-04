package com.susan.escuela.services.Calificaciones;

import com.susan.escuela.dto.Calificacion.CalificacionRequest;
import com.susan.escuela.dto.Calificacion.CalificacionResponse;
import com.susan.escuela.entities.Calificacion;
import com.susan.escuela.entities.Inscripcion;
import com.susan.escuela.exceptions.ConflictoException;
import com.susan.escuela.mappers.CalificacionMapper;
import com.susan.escuela.repositories.CalificacionesRepository;
import com.susan.escuela.repositories.InscripcionRepository;
import com.susan.escuela.services.CrudService;
import com.susan.escuela.utils.ServiceUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CalificacionServiceImpl implements CalificacionService {

    private final CalificacionesRepository calificacionesRepository;
    private final InscripcionRepository inscripcionRepository;
    private final CalificacionMapper calificacionMapper;


    @Override
    @Transactional(readOnly = true)
    public List<CalificacionResponse> listar() {

        return calificacionesRepository.findAll()
                .stream()
                .map(calificacionMapper::entidadAResponse)
                .toList();
    }


    @Override
    @Transactional(readOnly = true)
    public CalificacionResponse obtenerPorId(Long id) {

        Calificacion calificacion = ServiceUtils.obtenerEntidadOExcepcion(
                calificacionesRepository,
                id,
                Calificacion.class
        );

        return calificacionMapper.entidadAResponse(calificacion);
    }


    @Override
    public CalificacionResponse registrar(CalificacionRequest request) {

        Inscripcion inscripcion = ServiceUtils.obtenerEntidadOExcepcion(
                inscripcionRepository,
                request.id(),
                Inscripcion.class
        );

        validarCalificacionDuplicada(request.id());

        Calificacion calificacion = calificacionMapper.requestAEntidad(
                request,
                inscripcion
        );

        return calificacionMapper.entidadAResponse(
                calificacionesRepository.saveAndFlush(calificacion)
        );
    }


    @Override
    public CalificacionResponse actualizar(CalificacionRequest request, Long id) {

        Calificacion calificacion = ServiceUtils.obtenerEntidadOExcepcion(
                calificacionesRepository,
                id,
                Calificacion.class
        );

        Inscripcion inscripcion = ServiceUtils.obtenerEntidadOExcepcion(
                inscripcionRepository,
                request.id(),
                Inscripcion.class
        );

        validarCalificacionDuplicadaActualizar(request.id(), id);

        calificacion.actualizar(
                inscripcion,
                request.calificacion()
        );

        return calificacionMapper.entidadAResponse(
                calificacionesRepository.saveAndFlush(calificacion)
        );
    }


    @Override
    public void eliminar(Long id) {

        Calificacion calificacion = ServiceUtils.obtenerEntidadOExcepcion(
                calificacionesRepository,
                id,
                Calificacion.class
        );

        calificacionesRepository.delete(calificacion);
    }


    private void validarCalificacionDuplicada(Long idInscripcion) {

        if (calificacionesRepository.existsByInscripcion_Id(idInscripcion)) {
            throw new ConflictoException(
                    "La inscripción ya tiene una calificación registrada"
            );
        }
    }


    private void validarCalificacionDuplicadaActualizar(
            Long idInscripcion,
            Long idCalificacion) {

        if (calificacionesRepository.existsByInscripcion_IdAndIdNot(
                idInscripcion,
                idCalificacion
        )) {
            throw new ConflictoException(
                    "La inscripción ya tiene una calificación registrada"
            );
        }
    }
}