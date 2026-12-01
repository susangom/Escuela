package com.susan.escuela.mappers;

import com.susan.escuela.dto.Datos.DatosAula;
import com.susan.escuela.dto.Datos.DatosCurso;
import com.susan.escuela.dto.Datos.DatosHora;
import com.susan.escuela.dto.Datos.DatosMaestro;
import com.susan.escuela.dto.Grupo.GrupoRequest;
import com.susan.escuela.dto.Grupo.GrupoResponse;
import com.susan.escuela.entities.*;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class GrupoMapper {
    public Grupo requestAEntidad(GrupoRequest request, Maestro maestro, Curso curso, Aula aula) {
        return request == null
                ? null
                : Grupo.crearGrupo(maestro,
                curso,
                aula,
                request.periodo());

    }
    public GrupoResponse entidadAResponse(
            Grupo grupo,
            DatosCurso datosCurso,
            DatosMaestro datosMaestro,
            DatosAula datosAula,
            List<DatosHora> datosHoras
            ) {
        return grupo == null
                ? null
                : new GrupoResponse(
                        grupo.getId(),
                        datosCurso,
                        datosMaestro,
                        datosAula,
                        datosHoras,
                        grupo.getPeriodo()
                );
    }
}
