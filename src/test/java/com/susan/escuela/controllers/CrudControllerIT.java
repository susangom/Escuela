package com.susan.escuela.controllers;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
abstract class CrudControllerIT {
    @Autowired MockMvc mockMvc;

    protected abstract String recurso();
    protected abstract String requestValido();

    @Test
    void obtenerPorId_idNegativo_retorna400() throws Exception {
        // Arrange
        String endpoint = "/api/{recurso}/-1";
        // Act
        mockMvc.perform(get(endpoint, recurso()))
                // Assert
                .andExpect(status().isBadRequest())
                .andExpect(content().contentType("application/problem+json"))
                .andExpect(jsonPath("$.errores[0]").value("El ID debe ser positivo"));
    }

    @Test
    void registrar_bodyVacio_retorna400() throws Exception {
        // Arrange
        String endpoint = "/api/{recurso}";
        // Act
        mockMvc.perform(post(endpoint, recurso())
                        .contentType("application/json").content("{}"))
                // Assert
                .andExpect(status().isBadRequest())
                .andExpect(content().contentType("application/problem+json"))
                .andExpect(jsonPath("$.errores").isArray())
                .andExpect(jsonPath("$.detail").exists());
    }

    @Test
    void listar_registrosVacios_retorna200() throws Exception {
        // Arrange
        String endpoint = "/api/{recurso}";
        // Act
        mockMvc.perform(get(endpoint, recurso()))
                // Assert
                .andExpect(status().isOk());
    }

    @Test
    void obtenerPorId_idCero_retorna400() throws Exception {
        // Arrange
        String endpoint = "/api/{recurso}/0";
        // Act
        mockMvc.perform(get(endpoint, recurso()))
                // Assert
                .andExpect(status().isBadRequest())
                .andExpect(content().contentType("application/problem+json"))
                .andExpect(jsonPath("$.errores[0]").value("El ID debe ser positivo"));
    }

    @Test
    void obtenerPorId_idInexistente_retorna404() throws Exception {
        // Arrange
        String endpoint = "/api/{recurso}/99999";
        // Act
        mockMvc.perform(get(endpoint, recurso()))
                // Assert
                .andExpect(status().isNotFound())
                .andExpect(content().contentType("application/problem+json"));
    }

    @Test
    void actualizar_idNegativo_retorna400() throws Exception {
        // Arrange
        String endpoint = "/api/{recurso}/-1";
        // Act
        mockMvc.perform(put(endpoint, recurso()).contentType("application/json").content(requestValido()))
                // Assert
                .andExpect(status().isBadRequest())
                .andExpect(content().contentType("application/problem+json"))
                .andExpect(jsonPath("$.errores[0]").value("El ID debe ser positivo"));
    }

    @Test
    void eliminar_idInexistente_retorna404() throws Exception {
        // Arrange
        String endpoint = "/api/{recurso}/99999";
        // Act
        mockMvc.perform(delete(endpoint, recurso()))
                // Assert
                .andExpect(status().isNotFound())
                .andExpect(content().contentType("application/problem+json"));
    }
}
