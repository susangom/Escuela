package com.susan.escuela.services.aulas;

import com.susan.escuela.mappers.AulaMapper;
import com.susan.escuela.dto.Aula.AulaResponse;
import com.susan.escuela.entities.Aula;
import com.susan.escuela.exceptions.RecursoNoEncontradoException;
import com.susan.escuela.repositories.AulaRepository;
import com.susan.escuela.services.Aula.AulaServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AulaServiceTest {
    @Mock AulaRepository repository; @Mock AulaMapper mapper; @InjectMocks AulaServiceImpl service;
    @Test void listar_conAulas_retornaLista() {
        // Arrange
        when(repository.findAll()).thenReturn(List.of(Aula.builder().build()));
        when(mapper.entidadAResponse(any(Aula.class))).thenReturn(mock(AulaResponse.class));
        // Act
        var resultado = service.listar();
        // Assert
        assertEquals(1, resultado.size());
    }
    @Test void listar_sinAulas_retornaListaVacia() {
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
