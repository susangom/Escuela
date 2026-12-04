package com.susan.escuela.services.Curso;

import com.susan.escuela.dto.Curso.CursoRequest;
import com.susan.escuela.dto.Curso.CursoResponse;
import com.susan.escuela.entities.Curso;
import com.susan.escuela.mappers.CursoMapper;
import com.susan.escuela.repositories.CursoRepository;
import com.susan.escuela.utils.ServiceUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j

public class CursoServiceImpl implements CursoService {

    private final CursoRepository cursoRepository;
    private final CursoMapper cursoMapper;

    @Override
    public List<CursoResponse> listar() {
        log.info("Listando todas los cursos");

        return cursoRepository.findAll().stream()
                .map(cursoMapper::entidadAResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CursoResponse obtenerPorId(Long id) {
        return cursoMapper.entidadAResponse(obtenerCurso(id));
    }

    @Override
    public CursoResponse registrar(CursoRequest request) {
        log.info("Registrando nueva aula...");

        Curso curso = cursoMapper.requestAEntidad(request);

        cursoRepository.saveAndFlush(curso);

        log.info("Nueva aula {} registrada", curso.getId());

        return cursoMapper.entidadAResponse(curso);
    }

    @Override
    public CursoResponse actualizar(CursoRequest request, Long id) {
        Curso curso = obtenerCurso(id);

        log.info("Actualizando curso con id: {}", id);

        curso.actualizar(
                request.nombre(),
                request.descripcion(),
                request.creditos());

        cursoRepository.saveAndFlush(curso);

        return cursoMapper.entidadAResponse(curso);
    }

    @Override
    public void eliminar(Long id) {

        Curso curso = obtenerCurso(id);

        log.info("Eliminando curso con id: {}", id);

        cursoRepository.delete(curso);
        cursoRepository.flush();

        log.info("Curso {} eliminada", id);
    }

    private Curso obtenerCurso(Long id) {
        return ServiceUtils.obtenerEntidadOExcepcion(
                cursoRepository, id, Curso.class);
    }

}

