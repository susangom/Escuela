package com.susan.escuela.services.grupos;

import com.susan.escuela.mappers.GrupoMapper;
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
        // Act / Assert
        assertThrows(IllegalStateException.class, () -> service.listar());
    }
}
