package com.susan.escuela.controllers;

import com.susan.escuela.dto.Inscripcion.InscripcionRequest;
import com.susan.escuela.dto.Inscripcion.InscripcionResponse;
import com.susan.escuela.services.Inscripciones.InscripcionService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inscripciones")
@Tag(name = "API Inscripcion", description = "Metodos para gestion de inscripcion")

public class InscripcionesController extends CrudController<InscripcionRequest, InscripcionResponse, InscripcionService> {
        public InscripcionesController(InscripcionService service) {
            super(service);
        }
}
