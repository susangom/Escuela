
package com.susan.escuela.services.Grupo;

import com.susan.escuela.dto.Grupo.GrupoRequest;
import com.susan.escuela.dto.Grupo.GrupoResponse;
import com.susan.escuela.entities.*;
import com.susan.escuela.exceptions.ConflictoException;
import com.susan.escuela.mappers.GrupoMapper;
import com.susan.escuela.repositories.*;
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
public class GrupoServiceImpl implements GrupoService {

    private final GrupoRepository grupoRepository;
    private final CursoRepository cursoRepository;
    private final MaestroRepository maestroRepository;
    private final AulaRepository aulaRepository;
    private final GrupoMapper grupoMapper;

    @Override
    @Transactional(readOnly = true)
    public List<GrupoResponse> listar() {

        return grupoRepository.findAll()
                .stream()
                .map(grupoMapper::entidadAResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public GrupoResponse obtenerPorId(Long id) {

        Grupo grupo = ServiceUtils.obtenerEntidadOExcepcion(
                grupoRepository, id, Grupo.class);

        return grupoMapper.entidadAResponse(grupo);
    }

    @Override
    public GrupoResponse registrar(GrupoRequest request) {

        Curso curso = ServiceUtils.obtenerEntidadOExcepcion(
                cursoRepository, request.idCurso(), Curso.class);

        Maestro maestro = ServiceUtils.obtenerEntidadOExcepcion(
                maestroRepository, request.idMaestro(), Maestro.class);

        Aula aula = ServiceUtils.obtenerEntidadOExcepcion(
                aulaRepository, request.idAula(), Aula.class);

        validarGrupoDuplicadoRegistro(request);

        Grupo grupo = grupoMapper.requestAEntidad(
                request, curso, maestro, aula);

        Grupo grupoGuardado = grupoRepository.saveAndFlush(grupo);

        log.info("Grupo registrado con ID: {}", grupoGuardado.getId());

        return grupoMapper.entidadAResponse(grupoGuardado);
    }

    @Override
    public GrupoResponse actualizar(GrupoRequest request, Long id) {

        Grupo grupo = ServiceUtils.obtenerEntidadOExcepcion(
                grupoRepository, id, Grupo.class);

        Curso curso = ServiceUtils.obtenerEntidadOExcepcion(
                cursoRepository, request.idCurso(), Curso.class);

        Maestro maestro = ServiceUtils.obtenerEntidadOExcepcion(
                maestroRepository, request.idMaestro(), Maestro.class);

        Aula aula = ServiceUtils.obtenerEntidadOExcepcion(
                aulaRepository, request.idAula(), Aula.class);

        validarGrupoDuplicadoActualizacion(request, id);

        grupo.actualizar(
                curso,
                maestro,
                aula,
                request.periodo()
        );

        Grupo grupoActualizado = grupoRepository.saveAndFlush(grupo);

        log.info("Grupo actualizado con ID: {}", id);

        return grupoMapper.entidadAResponse(grupoActualizado);
    }

    @Override
    public void eliminar(Long id) {

        Grupo grupo = ServiceUtils.obtenerEntidadOExcepcion(
                grupoRepository, id, Grupo.class);

        grupoRepository.delete(grupo);

        log.info("Grupo eliminado con ID: {}", id);
    }

    private void validarGrupoDuplicadoRegistro(GrupoRequest request) {

        boolean existe =
                grupoRepository.existsByCursoIdAndMaestroIdAndAulaIdAndPeriodo(
                        request.idCurso(),
                        request.idMaestro(),
                        request.idAula(),
                        request.periodo()
                );

        if (existe) {
            throw new ConflictoException(
                    "Ya existe un grupo con el mismo curso, maestro, aula y periodo");
        }
    }

    private void validarGrupoDuplicadoActualizacion(
            GrupoRequest request, Long id) {

        boolean existe =
                grupoRepository.existsByCursoIdAndMaestroIdAndAulaIdAndPeriodoAndIdNot(
                        request.idCurso(),
                        request.idMaestro(),
                        request.idAula(),
                        request.periodo(),
                        id
                );

        if (existe) {
            throw new ConflictoException(
                    "Ya existe un grupo con el mismo curso, maestro, aula y periodo");
        }
    }
}
