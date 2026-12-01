package com.susan.escuela.mappers;

import com.susan.escuela.dto.Curso.CursoRequest;
import com.susan.escuela.dto.Curso.CursoResponse;
import com.susan.escuela.dto.Datos.DatosCurso;
import com.susan.escuela.entities.Curso;
import org.springframework.stereotype.Component;


@Component
public class CursoMapper {
    public Curso requestAEntidad(CursoRequest request){
        return request == null
                ? null
                : Curso.crearCurso(
                        request.nombre(),
                        request.descripcion(),
                        request.creditos());

    }
    public CursoResponse entidadAResponse(Curso curso){
        return curso == null
                ? null
                : new CursoResponse(
                        curso.getId(),
                        curso.getNombreCurso(),
                        curso.getDescripcion(),
                        curso.getCreditos());
    }

    public DatosCurso entidadADatosCurso(Curso entidad){
        return entidad == null
                ? null
                : new DatosCurso(
                        entidad.getNombreCurso(),
                entidad.getDescripcion(),
                entidad.getCreditos()
        );
    }
}
