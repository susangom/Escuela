
package com.susan.escuela.controllers;

import com.susan.escuela.dto.Horario.HorarioRequest;
import com.susan.escuela.dto.Horario.HorarioResponse;
import com.susan.escuela.services.Horario.HorarioService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/horarios")
@Tag(name = "API Horario", description = "Metodos para gestion de horario")

public class HorarioController extends CrudController<HorarioRequest, HorarioResponse, HorarioService> {
    public HorarioController(HorarioService service) {
        super(service);
    }
}
