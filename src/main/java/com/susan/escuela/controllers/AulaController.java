package com.susan.escuela.controllers;

import com.susan.escuela.dto.Aula.AulaRequest;
import com.susan.escuela.dto.Aula.AulaResponse;
import com.susan.escuela.services.Aula.AulaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/aulas")
@Tag(name = "API Aula", description = "Metodos para gestion de aula")
public class AulaController extends CrudController<AulaRequest, AulaResponse, AulaService> {

    public AulaController(AulaService service) {
        super(service);
    }
}
