package com.susan.escuela.services.alumnos;

import com.susan.escuela.mappers.AlumnoMapper;
import com.susan.escuela.dto.Alumno.AlumnoResponse;
import com.susan.escuela.entities.Alumno;
import com.susan.escuela.exceptions.RecursoNoEncontradoException;
import com.susan.escuela.repositories.AlumnoRepository;
import com.susan.escuela.repositories.InscripcionRepository;
import com.susan.escuela.services.Alumno.AlumnoServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AlumnoServiceTest {
    @Mock AlumnoRepository repository; @Mock InscripcionRepository inscripciones; @Mock AlumnoMapper mapper;
    @InjectMocks AlumnoServiceImpl service;
    @Test void listar_conAlumnos_retornaLista() {
        // Arrange
        when(repository.findAll()).thenReturn(List.of(Alumno.builder().build()));
        when(mapper.entidadAResponse(any(Alumno.class))).thenReturn(mock(AlumnoResponse.class));
        // Act
        var resultado = service.listar();
        // Assert
        assertEquals(1, resultado.size());
    }
    @Test void listar_sinAlumnos_retornaListaVacia() {
        // Arrange
        when(repository.findAll()).thenReturn(List.of());
        // Act
        var resultado = service.listar();
        // Assert
        assertTrue(resultado.isEmpty());
    }
    @Test void listar_errorDeRepositorio_propagaExcepcion() {
        // Arrange
        when(repository.findAll()).thenThrow(new IllegalStateException("repositorio"));
        // Act
        // Assert
        assertThrows(IllegalStateException.class, () -> service.listar());
    }

    @Test void obtenerPorId_idInexistente_lanzaRecursoNoEncontradoException() {
        // Arrange
        when(repository.findById(404L)).thenReturn(java.util.Optional.empty());
        // Act
        org.junit.jupiter.api.function.Executable accion = () -> service.obtenerPorId(404L);
        // Assert
        assertThrows(RecursoNoEncontradoException.class, accion);
        verifyNoInteractions(mapper);
    }
}
