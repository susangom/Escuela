package com.susan.escuela.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
abstract class CrudControllerIT {
    @Autowired MockMvc mockMvc;

    protected abstract String recurso();

    @Test
    void obtenerPorId_idNegativo_retorna400() throws Exception {
        // Arrange / Act / Assert
        mockMvc.perform(get("/api/{recurso}/-1", recurso()))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentType("application/problem+json"));
    }

    @Test
    void registrar_bodyVacio_retorna400() throws Exception {
        // Arrange / Act / Assert
        mockMvc.perform(post("/api/{recurso}", recurso())
                        .contentType("application/json").content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentType("application/problem+json"));
    }
}
