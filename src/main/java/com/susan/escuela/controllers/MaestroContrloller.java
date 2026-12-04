package com.susan.escuela.controllers;

import com.susan.escuela.dto.Maestro.MaestroRequest;
import com.susan.escuela.dto.Maestro.MaestroResponse;
import com.susan.escuela.services.Maestro.MaestroService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/maestros")
@Tag(name = "API Maestro", description = "Metodos para gestion de maestros")
public class MaestroContrloller extends CrudController<MaestroRequest, MaestroResponse, MaestroService> {

    public MaestroContrloller(MaestroService service) {
        super(service);
    }
}
