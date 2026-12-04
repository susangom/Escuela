package com.susan.escuela.services.aulas;

import com.susan.escuela.mappers.AulaMapper;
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
        // Act / Assert
        assertThrows(IllegalStateException.class, () -> service.listar());
    }
}
