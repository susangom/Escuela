package com.susan.escuela.controllers;

import com.susan.escuela.dto.Alumno.AlumnoRequest;
import com.susan.escuela.dto.Alumno.AlumnoResponse;
import com.susan.escuela.entities.Alumno;
import com.susan.escuela.services.AlumnoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/alumnos")
@Tag(name = "API Alumnos", description = "Metodos para gestion de alumnos")

public class AlumnoController extends CrudController<AlumnoRequest, AlumnoResponse, AlumnoService> {

    public AlumnoController(AlumnoService service) {
        super(service);
    }
}
