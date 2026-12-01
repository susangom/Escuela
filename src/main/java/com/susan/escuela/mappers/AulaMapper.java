package com.susan.escuela.mappers;

import com.susan.escuela.dto.Aula.AulaRequest;
import com.susan.escuela.dto.Aula.AulaResponse;
import com.susan.escuela.entities.Aula;
import org.springframework.stereotype.Component;

@Component
public class AulaMapper {

    public Aula requestAEntidad(AulaRequest request){
        return request == null
                ? null
                : Aula.crearAula(request.nombre(), request.capacidad());

    }
    public AulaResponse entidadAResponse(Aula aula){
        return aula == null
                ? null
                : new AulaResponse(
                        aula.getId(),
                        aula.getNombre(),
                        aula.getCapacidad());
    }
}
