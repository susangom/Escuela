package com.susan.escuela.mappers;

import com.susan.escuela.dto.Datos.DatosMaestro;
import com.susan.escuela.dto.Maestro.MaestroRequest;
import com.susan.escuela.dto.Maestro.MaestroResponse;
import com.susan.escuela.dto.Datos.DatosCurso;
import com.susan.escuela.entities.Grupo;
import com.susan.escuela.entities.Maestro;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
@RequiredArgsConstructor

public class MaestroMapper implements CommonMapper<MaestroRequest, MaestroResponse, Maestro>{

    private final CursoMapper cursoMapper;

    @Override
    public Maestro requestAEntidad(MaestroRequest request) {
        return request == null
                ? null
                : Maestro.crearMaestro(
                request.nombre(),
                request.apellidoPaterno(),
                request.apellidoMaterno(),
                request.email(),
                request.telefono()
        );

    }

    @Override
    public MaestroResponse entidadAResponse(Maestro entidad) {

        return entidad == null
                ? null
                : new MaestroResponse(
                entidad.getId(),
                entidad.obtenerNombreCompleto(),
                entidad.getEmail(),
                entidad.getTelefono(),
                entidadADatosCurso(entidad));
    }

    public List<DatosCurso> entidadADatosCurso(Maestro entidad){
        return entidad == null
                ? List.of()
                :entidad.getGrupos().stream()
                .map(Grupo::getCurso)
                .map(cursoMapper::entidadADatosCurso)
                .toList();
    }

    public DatosMaestro entidadADatosMaestro(Maestro entidad) {
        return entidad == null
                ? null
                : new DatosMaestro(
                entidad.obtenerNombreCompleto(),
                entidad.getEmail(),
                entidad.getTelefono()
        );
    }




}
