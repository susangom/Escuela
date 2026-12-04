package com.susan.escuela.services.aulas;

import com.susan.escuela.mappers.AulaMapper;
import com.susan.escuela.dto.Aula.AulaRequest;
import com.susan.escuela.dto.Aula.AulaResponse;
import com.susan.escuela.entities.Aula;
import com.susan.escuela.exceptions.ConflictoException;
import com.susan.escuela.exceptions.RecursoNoEncontradoException;
import com.susan.escuela.repositories.AulaRepository;
import com.susan.escuela.services.Aula.AulaServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.ArgumentCaptor;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AulaServiceTest {
    @Mock AulaRepository repository; @Mock AulaMapper mapper; @InjectMocks AulaServiceImpl service;

    @Test void registrar_datosValidos_registraAula() {
        // Arrange
        AulaRequest request = new AulaRequest("Aula 101", 30);
        AulaMapper mapperReal = new AulaMapper();
        when(mapper.requestAEntidad(request)).thenAnswer(invocation -> mapperReal.requestAEntidad(request));
        when(mapper.entidadAResponse(any(Aula.class)))
                .thenAnswer(invocation -> mapperReal.entidadAResponse(invocation.getArgument(0)));
        ArgumentCaptor<Aula> aulaGuardada = ArgumentCaptor.forClass(Aula.class);

        // Act
        AulaResponse respuesta = service.registrar(request);

        // Assert
        verify(repository).saveAndFlush(aulaGuardada.capture());
        assertAll(
                () -> assertEquals("Aula 101", aulaGuardada.getValue().getNombre()),
                () -> assertEquals(30, aulaGuardada.getValue().getCapacidad()),
                () -> assertEquals("Aula 101", respuesta.nombre()),
                () -> assertEquals(30, respuesta.capacidad()));
    }

    @Test void registrar_nombreDuplicado_lanzaConflictoException() {
        // Arrange
        AulaRequest request = new AulaRequest("Aula 101", 30);
        when(repository.existsByNombreIgnoreCase("Aula 101")).thenReturn(true);
        when(mapper.requestAEntidad(request)).thenReturn(Aula.crearAula("Aula 101", 30));

        // Act
        org.junit.jupiter.api.function.Executable accion = () -> service.registrar(request);

        // Assert
        assertThrows(ConflictoException.class, accion);
        verify(repository, never()).saveAndFlush(any(Aula.class));
    }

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
