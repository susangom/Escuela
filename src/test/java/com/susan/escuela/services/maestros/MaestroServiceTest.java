package com.susan.escuela.services.maestros;

import com.susan.escuela.mappers.MaestroMapper;
import com.susan.escuela.repositories.GrupoRepository;
import com.susan.escuela.repositories.MaestroRepository;
import com.susan.escuela.services.Maestro.MaestroServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MaestroServiceTest {
    @Mock MaestroRepository repository; @Mock GrupoRepository grupos; @Mock MaestroMapper mapper;
    @InjectMocks MaestroServiceImpl service;
    @Test void listar_sinMaestros_retornaListaVacia() {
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
