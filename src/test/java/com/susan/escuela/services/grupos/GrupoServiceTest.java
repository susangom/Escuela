package com.susan.escuela.services.grupos;

import com.susan.escuela.mappers.GrupoMapper;
import com.susan.escuela.dto.Grupo.GrupoResponse;
import com.susan.escuela.entities.Grupo;
import com.susan.escuela.exceptions.RecursoNoEncontradoException;
import com.susan.escuela.repositories.*;
import com.susan.escuela.services.Grupo.GrupoServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GrupoServiceTest {
    @Mock GrupoRepository repository; @Mock CursoRepository cursos; @Mock MaestroRepository maestros; @Mock AulaRepository aulas;
    @Mock InscripcionRepository inscripciones; @Mock HorarioRepository horarios; @Mock GrupoMapper mapper;
    @InjectMocks GrupoServiceImpl service;
    @Test void listar_conGrupos_retornaLista() {
        // Arrange
        when(repository.findAll()).thenReturn(List.of(Grupo.builder().build()));
        when(mapper.entidadAResponse(any(Grupo.class))).thenReturn(mock(GrupoResponse.class));
        // Act
        var resultado = service.listar();
        // Assert
        assertEquals(1, resultado.size());
    }
    @Test void listar_sinGrupos_retornaListaVacia() {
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
