
package com.susan.escuela.services.Aula;

import com.susan.escuela.dto.Aula.AulaRequest;
import com.susan.escuela.dto.Aula.AulaResponse;
import com.susan.escuela.entities.Aula;
import com.susan.escuela.exceptions.ConflictoException;
import com.susan.escuela.mappers.AulaMapper;
import com.susan.escuela.repositories.AulaRepository;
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
public class AulaServiceImpl implements AulaService {

    private final AulaRepository aulaRepository;

    private final AulaMapper aulaMapper;

    @Override
    @Transactional(readOnly = true)
    public List<AulaResponse> listar() {

        log.info("Listando todas las aulas");

        return aulaRepository.findAll().stream()
                .map(aulaMapper::entidadAResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public AulaResponse obtenerPorId(Long id) {
        return aulaMapper.entidadAResponse(obtenerAula(id));
    }

    @Override
    public AulaResponse registrar(AulaRequest request) {

        log.info("Registrando nueva aula...");

        if (aulaRepository.existsByNombreIgnoreCase(request.nombre())) {
            throw new ConflictoException("Ya existe un aula con el nombre " + request.nombre());
        }

        Aula aula = aulaMapper.requestAEntidad(request);

        aulaRepository.saveAndFlush(aula);

        log.info("Nueva aula {} registrada", aula.getId());

        return aulaMapper.entidadAResponse(aula);
    }

    @Override
    public AulaResponse actualizar(AulaRequest request, Long id) {

        Aula aula = obtenerAula(id);

        if (aulaRepository.existsByNombreIgnoreCaseAndIdNot(request.nombre(), id)) {
            throw new ConflictoException("Ya existe un aula con el nombre " + request.nombre());
        }

        log.info("Actualizando aula con id: {}", id);

        aula.actualizarAula(
                request.nombre(),
                request.capacidad()
        );

        aulaRepository.saveAndFlush(aula);

        return aulaMapper.entidadAResponse(aula);
    }

    @Override
    public void eliminar(Long id) {

        Aula aula = obtenerAula(id);

        log.info("Eliminando aula con id: {}", id);

        aulaRepository.delete(aula);
        aulaRepository.flush();

        log.info("Aula {} eliminada", id);
    }

    private Aula obtenerAula(Long id) {
        return ServiceUtils.obtenerEntidadOExcepcion(
                aulaRepository, id, Aula.class);
    }
}
