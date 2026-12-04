package com.susan.escuela.controllers;

import com.susan.escuela.dto.Calificacion.CalificacionRequest;
import com.susan.escuela.dto.Calificacion.CalificacionResponse;
import com.susan.escuela.services.Calificaciones.CalificacionService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.susan.escuela.controllers.CrudController;

@RestController
@RequestMapping("/api/calificaciones")
@Tag(
        name = "API Calificaciones",
        description = "Metodos para gestion de calificaciones"
)
public class CalificacionController extends CrudController<CalificacionRequest, CalificacionResponse, CalificacionService> {

    public CalificacionController(CalificacionService service) {
        super(service);
    }
}