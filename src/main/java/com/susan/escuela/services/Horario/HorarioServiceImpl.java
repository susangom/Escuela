
package com.susan.escuela.services.Horario;

import com.susan.escuela.dto.Horario.HorarioRequest;
import com.susan.escuela.dto.Horario.HorarioResponse;
import com.susan.escuela.entities.Grupo;
import com.susan.escuela.entities.Horario;
import com.susan.escuela.exceptions.ConflictoException;
import com.susan.escuela.exceptions.DatoInvalidoException;
import com.susan.escuela.mappers.HorarioMapper;
import com.susan.escuela.repositories.GrupoRepository;
import com.susan.escuela.repositories.HorarioRepository;
import com.susan.escuela.utils.ServiceUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class HorarioServiceImpl implements HorarioService {

    private final HorarioRepository horarioRepository;
    private final GrupoRepository grupoRepository;
    private final HorarioMapper horarioMapper;

    @Override
    @Transactional(readOnly = true)
    public List<HorarioResponse> listar() {

        return horarioRepository.findAll()
                .stream()
                .map(horarioMapper::entidadAResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public HorarioResponse obtenerPorId(Long id) {

        Horario horario = ServiceUtils.obtenerEntidadOExcepcion(
                horarioRepository, id, Horario.class);

        return horarioMapper.entidadAResponse(horario);
    }

    @Override
    public HorarioResponse registrar(HorarioRequest request) {

        Grupo grupo = ServiceUtils.obtenerEntidadOExcepcion(
                grupoRepository, request.idGrupo(), Grupo.class);

        Horario horario = horarioMapper.requestAEntidad(request, grupo);

        validarHoras(horario);
        validarTraslapesRegistro(horario);

        Horario horarioGuardado = horarioRepository.saveAndFlush(horario);

        log.info("Horario registrado con ID: {}", horarioGuardado.getId());

        return horarioMapper.entidadAResponse(horarioGuardado);
    }

    @Override
    public HorarioResponse actualizar(HorarioRequest request, Long id) {

        Horario horario = ServiceUtils.obtenerEntidadOExcepcion(
                horarioRepository, id, Horario.class);

        Grupo grupo = ServiceUtils.obtenerEntidadOExcepcion(
                grupoRepository, request.idGrupo(), Grupo.class);

        Horario datosHorario = horarioMapper.requestAEntidad(request);

        horario.actualizar(
                grupo,
                datosHorario.getDiaSemana(),
                datosHorario.getHoraInicio(),
                datosHorario.getHoraFin()
        );

        validarHoras(horario);
        validarTraslapesActualizacion(horario, id);

        Horario horarioActualizado = horarioRepository.saveAndFlush(horario);

        log.info("Horario actualizado con ID: {}", id);

        return horarioMapper.entidadAResponse(horarioActualizado);
    }

    @Override
    public void eliminar(Long id) {

        Horario horario = ServiceUtils.obtenerEntidadOExcepcion(
                horarioRepository, id, Horario.class);

        horarioRepository.delete(horario);

        log.info("Horario eliminado con ID: {}", id);
    }

    private void validarHoras(Horario horario) {

        LocalTime horaInicio = LocalTime.parse(horario.getHoraInicio());
        LocalTime horaFin = LocalTime.parse(horario.getHoraFin());

        if (!horaFin.isAfter(horaInicio)) {
            throw new DatoInvalidoException(
                    "La hora de fin debe ser posterior a la hora de inicio");
        }
    }

    private void validarTraslapesRegistro(Horario horario) {

        Grupo grupo = horario.getGrupo();

        boolean traslapeGrupo =
                horarioRepository.existsByGrupo_IdAndDiaSemanaAndHoraInicioLessThanAndHoraFinGreaterThan(
                        grupo.getId(),
                        horario.getDiaSemana(),
                        horario.getHoraFin(),
                        horario.getHoraInicio()
                );

        if (traslapeGrupo) {
            throw new ConflictoException(
                    "El grupo ya tiene un horario asignado en ese día y horario");
        }

        boolean aulaDoble =
                horarioRepository.existsByGrupo_Aula_IdAndGrupo_PeriodoAndDiaSemanaAndHoraInicioLessThanAndHoraFinGreaterThan(
                        grupo.getAula().getId(),
                        grupo.getPeriodo(),
                        horario.getDiaSemana(),
                        horario.getHoraFin(),
                        horario.getHoraInicio()
                );

        if (aulaDoble) {
            throw new ConflictoException(
                    "El aula ya está ocupada en ese día y horario durante el mismo periodo");
        }
    }

    private void validarTraslapesActualizacion(Horario horario, Long id) {

        Grupo grupo = horario.getGrupo();

        boolean traslapeGrupo =
                horarioRepository.existsByGrupo_IdAndDiaSemanaAndHoraInicioLessThanAndHoraFinGreaterThanAndIdNot(
                        grupo.getId(),
                        horario.getDiaSemana(),
                        horario.getHoraFin(),
                        horario.getHoraInicio(),
                        id
                );

        if (traslapeGrupo) {
            throw new ConflictoException(
                    "El grupo ya tiene un horario asignado en ese día y horario");
        }

        boolean aulaDoble =
                horarioRepository.existsByGrupo_Aula_IdAndGrupo_PeriodoAndDiaSemanaAndHoraInicioLessThanAndHoraFinGreaterThanAndIdNot(
                        grupo.getAula().getId(),
                        grupo.getPeriodo(),
                        horario.getDiaSemana(),
                        horario.getHoraFin(),
                        horario.getHoraInicio(),
                        id
                );

        if (aulaDoble) {
            throw new ConflictoException(
                    "El aula ya está ocupada en ese día y horario durante el mismo periodo");
        }
    }
}
