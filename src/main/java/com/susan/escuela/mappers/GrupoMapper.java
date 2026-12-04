package com.susan.escuela.mappers;

import com.susan.escuela.dto.Datos.DatosAula;
import com.susan.escuela.dto.Datos.DatosCurso;
import com.susan.escuela.dto.Datos.DatosGrupo;
import com.susan.escuela.dto.Datos.DatosMaestro;
import com.susan.escuela.dto.Grupo.GrupoRequest;
import com.susan.escuela.dto.Grupo.GrupoResponse;
import com.susan.escuela.entities.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GrupoMapper implements CommonMapper<GrupoRequest, GrupoResponse, Grupo> {

    @Override
    public Grupo requestAEntidad(GrupoRequest request) {

        return request == null
                ? null
                : Grupo.crear(
                request.periodo(),
                Curso.crear("Matemáticas I", null, 6), Maestro.crearMaestro("Ana", "Pérez", "López", "ana@escuela.com", "5512345678"), Aula.crearAula("Aula 101", 30));
    }

    public Grupo requestAEntidad(GrupoRequest request, Curso curso, Maestro maestro, Aula aula) {
        if (request == null) {
            return null;
        }
        Grupo grupo = requestAEntidad(request);

        grupo.asignarCurso(curso);
        grupo.asignarMaestro(maestro);
        grupo.asignarAula(aula);

        return grupo;
    }

    @Override
    public GrupoResponse entidadAResponse(Grupo grupo) {
        return grupo == null
                ? null
                : new GrupoResponse(
                grupo.getId(),
                entidadADatosCurso(grupo),
                entidadADatosMaestro(grupo),
                entidadADatosAula(grupo),
                grupo.getHorarios()
                        .stream()
                        .map(Horario::descripcionHorario).toList(),
                grupo.getPeriodo());
    }



    public DatosCurso entidadADatosCurso(Grupo entidad) {
        if (entidad.getCurso() == null) {
            return null;
        }
        return new DatosCurso(
                entidad.getCurso().getNombre(),
                entidad.getCurso().getDescripcion(),
                entidad.getCurso().getCreditos()
        );
    }

    public DatosMaestro entidadADatosMaestro(Grupo entidad){
        if(entidad.getMaestro()== null){
            return null;
        }
        return new DatosMaestro(
                entidad.getMaestro().obtenerNombreCompleto(),
                entidad.getMaestro().getEmail(),
                entidad.getMaestro().getTelefono()
        );
    }

    public DatosAula entidadADatosAula(Grupo entidad){
        if (entidad.getAula() == null){
            return null;
        }
        return new DatosAula(
                entidad.getAula().getNombre(),
                entidad.getAula().getCapacidad()
        );
    }
    public DatosGrupo entidadADatosGrupo(Grupo grupo) {
        return grupo == null
                ? null
                : new DatosGrupo(
                grupo.getCurso().getNombre(),
                grupo.getMaestro().obtenerNombreCompleto(),
                grupo.getAula().getNombre(),
                grupo.getPeriodo());
    }


}