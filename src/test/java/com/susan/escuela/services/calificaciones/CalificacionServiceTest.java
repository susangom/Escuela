package com.susan.escuela.services.calificaciones;

import com.susan.escuela.mappers.CalificacionMapper;
import com.susan.escuela.dto.Calificacion.CalificacionResponse;
import com.susan.escuela.entities.Calificacion;
import com.susan.escuela.exceptions.RecursoNoEncontradoException;
import com.susan.escuela.repositories.CalificacionesRepository;
import com.susan.escuela.repositories.InscripcionRepository;
import com.susan.escuela.services.Calificaciones.CalificacionServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CalificacionServiceTest {
    @Mock CalificacionesRepository repository; @Mock InscripcionRepository inscripciones;
    @Mock CalificacionMapper mapper; @InjectMocks CalificacionServiceImpl service;
    @Test void listar_conCalificaciones_retornaLista() {
        // Arrange
        when(repository.findAll()).thenReturn(List.of(Calificacion.builder().build()));
        when(mapper.entidadAResponse(any(Calificacion.class))).thenReturn(mock(CalificacionResponse.class));
        // Act
        var resultado = service.listar();
        // Assert
        assertEquals(1, resultado.size());
    }
    @Test void listar_sinCalificaciones_retornaListaVacia() {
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
