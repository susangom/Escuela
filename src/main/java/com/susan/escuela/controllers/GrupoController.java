package com.susan.escuela.controllers;


import com.susan.escuela.dto.Grupo.GrupoRequest;
import com.susan.escuela.dto.Grupo.GrupoResponse;
import com.susan.escuela.services.Grupo.GrupoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/grupos")
@Tag(name = "API Grupo", description = "Metodos para gestion de grupo")

public class GrupoController extends CrudController<GrupoRequest, GrupoResponse, GrupoService> {
    public GrupoController(GrupoService service) {
        super(service);
    }
}
