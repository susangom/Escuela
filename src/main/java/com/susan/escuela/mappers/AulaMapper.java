package com.susan.escuela.mappers;

import com.susan.escuela.dto.Aula.AulaRequest;
import com.susan.escuela.dto.Aula.AulaResponse;
import com.susan.escuela.dto.Datos.DatosAula;
import com.susan.escuela.entities.Aula;
import org.springframework.stereotype.Component;

@Component
public class AulaMapper implements CommonMapper<AulaRequest, AulaResponse, Aula> {

    @Override
    public Aula requestAEntidad(AulaRequest request){
        return request == null
                ? null
                : Aula.crearAula(
                        request.nombre(),
                        request.capacidad());

    }
    public AulaResponse entidadAResponse(Aula entidad){
        return entidad == null
                ? null
                : new AulaResponse(
                        entidad.getId(),
                        entidad.getNombre(),
                        entidad.getCapacidad());
    }
    public DatosAula entidadADatosAula(Aula entidad) {
        return entidad == null
                ? null
                : new DatosAula(
                entidad.getNombre(),
                entidad.getCapacidad()
        );
    }
}
