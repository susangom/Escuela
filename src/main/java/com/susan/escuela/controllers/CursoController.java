package com.susan.escuela.controllers;

import com.susan.escuela.dto.Curso.CursoRequest;
import com.susan.escuela.dto.Curso.CursoResponse;
import com.susan.escuela.services.Curso.CursoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cursos")
@Tag(name = "API Curso", description = "Metodos para gestion de curso")

public class CursoController extends CrudController<CursoRequest, CursoResponse, CursoService> {

    public CursoController(CursoService service) {
        super(service);
    }
}
