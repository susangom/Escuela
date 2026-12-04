package com.susan.escuela.services.alumnos;

import com.susan.escuela.mappers.AlumnoMapper;
import com.susan.escuela.dto.Alumno.AlumnoRequest;
import com.susan.escuela.dto.Alumno.AlumnoResponse;
import com.susan.escuela.entities.Alumno;
import com.susan.escuela.entities.Calificacion;
import com.susan.escuela.entities.Curso;
import com.susan.escuela.entities.Grupo;
import com.susan.escuela.entities.Inscripcion;
import com.susan.escuela.exceptions.RecursoNoEncontradoException;
import com.susan.escuela.exceptions.DatoInvalidoException;
import com.susan.escuela.exceptions.EntidadRelacionadaException;
import com.susan.escuela.repositories.AlumnoRepository;
import com.susan.escuela.repositories.InscripcionRepository;
import com.susan.escuela.services.Alumno.AlumnoServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import java.math.BigDecimal;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.mockito.ArgumentCaptor;

@ExtendWith(MockitoExtension.class)
class AlumnoServiceTest {
    @Mock AlumnoRepository repository; @Mock InscripcionRepository inscripciones; @Mock AlumnoMapper mapper;
    @InjectMocks AlumnoServiceImpl service;

    @Test void registrar_datosValidos_generaMatriculaYEmail() {
        // Arrange
        AlumnoRequest request = new AlumnoRequest("Ana", "López", "Ruiz");
        String email = "ana.lopez@alumnos.com";
        String matricula = "A202500001";
        when(repository.generarEmail("Ana", "López", "Ruiz")).thenReturn(email);
        when(repository.generarMatricula("Ana", "López", "Ruiz")).thenReturn(matricula);
        AlumnoMapper mapperReal = new AlumnoMapper();
        when(mapper.requestAEntidad(request, email, matricula))
                .thenAnswer(invocation -> mapperReal.requestAEntidad(
                        invocation.getArgument(0), invocation.getArgument(1), invocation.getArgument(2)));
        when(mapper.entidadAResponse(any(Alumno.class)))
                .thenAnswer(invocation -> mapperReal.entidadAResponse(invocation.getArgument(0)));
        ArgumentCaptor<Alumno> alumnoGuardado = ArgumentCaptor.forClass(Alumno.class);

        // Act
        service.registrar(request);

        // Assert
        verify(repository).saveAndFlush(alumnoGuardado.capture());
        assertAll(() -> assertEquals(email, alumnoGuardado.getValue().getEmail()),
                () -> assertEquals(matricula, alumnoGuardado.getValue().getMatricula()));
    }

    @Test void registrar_nombreVacio_lanzaDatoInvalidoException() {
        // Arrange
        AlumnoRequest request = new AlumnoRequest(" ", "López", "Ruiz");
        when(repository.generarEmail("", "López", "Ruiz")).thenReturn("ana.lopez@alumnos.com");
        when(repository.generarMatricula("", "López", "Ruiz")).thenReturn("A202500001");
        AlumnoMapper mapperReal = new AlumnoMapper();
        when(mapper.requestAEntidad(request, "ana.lopez@alumnos.com", "A202500001"))
                .thenAnswer(invocation -> mapperReal.requestAEntidad(
                        invocation.getArgument(0), invocation.getArgument(1), invocation.getArgument(2)));

        // Act
        org.junit.jupiter.api.function.Executable accion = () -> service.registrar(request);

        // Assert
        assertThrows(DatoInvalidoException.class, accion);
        verify(repository, never()).saveAndFlush(any(Alumno.class));
    }

    @Test void obtenerPorId_alumnoExistente_retornaAlumnoConPromedio() {
        // Arrange
        Curso curso = Curso.builder().nombre("Matemáticas I").build();
        Grupo grupo = Grupo.builder().curso(curso).periodo("2026-01").build();
        Calificacion calificacion = Calificacion.builder()
                .calificacion(new BigDecimal("8.00")).build();
        Inscripcion inscripcion = Inscripcion.builder().grupo(grupo).calificacion(calificacion).build();
        Alumno alumno = Alumno.builder().id(1L).nombre("Ana").apellidoPaterno("López")
                .apellidoMaterno("Ruiz").email("ana@alumnos.com").matricula("A202500001")
                .inscripciones(List.of(inscripcion)).build();
        when(repository.findById(1L)).thenReturn(Optional.of(alumno));
        when(mapper.entidadAResponse(alumno))
                .thenAnswer(invocation -> new AlumnoMapper().entidadAResponse(alumno));

        // Act
        AlumnoResponse respuesta = service.obtenerPorId(1L);

        // Assert
        assertEquals(new BigDecimal("8.00"), respuesta.promedio());
    }

    @Test void obtenerPorId_sinCalificaciones_retornaPromedioCero() {
        // Arrange
        Alumno alumno = Alumno.builder().id(2L).nombre("Luis").apellidoPaterno("Pérez")
                .apellidoMaterno("Díaz").email("luis@alumnos.com").matricula("A202500002")
                .inscripciones(List.of()).build();
        when(repository.findById(2L)).thenReturn(Optional.of(alumno));
        when(mapper.entidadAResponse(alumno))
                .thenAnswer(invocation -> new AlumnoMapper().entidadAResponse(alumno));

        // Act
        AlumnoResponse respuesta = service.obtenerPorId(2L);

        // Assert
        assertEquals(BigDecimal.ZERO, respuesta.promedio());
    }

    @Test void obtenerPorId_conCalificacionesNulas_ignoraNulosEnPromedio() {
        // Arrange
        Curso curso = Curso.builder().nombre("Matemáticas I").build();
        Grupo grupo = Grupo.builder().curso(curso).periodo("2026-01").build();
        Calificacion calificacion = Calificacion.builder()
                .calificacion(new BigDecimal("8.00")).build();
        Inscripcion inscripcionCalificada = Inscripcion.builder()
                .grupo(grupo).calificacion(calificacion).build();
        Inscripcion inscripcionSinCalificacion = Inscripcion.builder()
                .grupo(grupo).calificacion(null).build();
        Alumno alumno = Alumno.builder().id(5L).nombre("Ana").apellidoPaterno("López")
                .apellidoMaterno("Ruiz").email("ana@alumnos.com").matricula("A202500006")
                .inscripciones(List.of(inscripcionCalificada, inscripcionSinCalificacion)).build();
        when(repository.findById(5L)).thenReturn(Optional.of(alumno));
        when(mapper.entidadAResponse(alumno))
                .thenAnswer(invocation -> new AlumnoMapper().entidadAResponse(alumno));

        // Act
        AlumnoResponse respuesta = service.obtenerPorId(5L);

        // Assert
        assertAll(
                () -> assertEquals(new BigDecimal("8.00"), respuesta.promedio()),
                () -> assertEquals(2, respuesta.calificaciones().size()),
                () -> assertNull(respuesta.calificaciones().get(1).calificacion()));
    }

    @Test void actualizar_nombreDistinto_actualizaDatosYRegeneraIdentificadores() {
        // Arrange
        Alumno alumno = Alumno.builder().id(3L).nombre("Luis").apellidoPaterno("Pérez")
                .apellidoMaterno("Díaz").email("luis.perez@alumnos.com").matricula("A202500003")
                .inscripciones(List.of()).build();
        AlumnoRequest request = new AlumnoRequest("Luis Alberto", "Pérez", "Díaz");
        when(repository.findById(3L)).thenReturn(Optional.of(alumno));
        when(repository.generarEmail("Luis Alberto", "Pérez", "Díaz"))
                .thenReturn("luis.alberto.perez@alumnos.com");
        when(repository.generarMatricula("Luis Alberto", "Pérez", "Díaz"))
                .thenReturn("A202500004");
        when(mapper.entidadAResponse(alumno)).thenReturn(mock(AlumnoResponse.class));

        // Act
        service.actualizar(request, 3L);

        // Assert
        assertAll(
                () -> assertEquals("Luis Alberto", alumno.getNombre()),
                () -> assertEquals("luis.alberto.perez@alumnos.com", alumno.getEmail()),
                () -> assertEquals("A202500004", alumno.getMatricula()),
                () -> verify(repository).generarEmail("Luis Alberto", "Pérez", "Díaz"),
                () -> verify(repository).generarMatricula("Luis Alberto", "Pérez", "Díaz"));
    }

    @Test void actualizar_cambiaSoloApellidoMaterno_regeneraMatriculaYEmail() {
        // Arrange
        Alumno alumno = Alumno.builder().id(6L).nombre("Luis").apellidoPaterno("Pérez")
                .apellidoMaterno("Díaz").email("luis.perez@alumnos.com").matricula("A202500007")
                .inscripciones(List.of()).build();
        AlumnoRequest request = new AlumnoRequest("Luis", "Pérez", "García");
        when(repository.findById(6L)).thenReturn(Optional.of(alumno));
        when(repository.generarEmail("Luis", "Pérez", "García"))
                .thenReturn("luis.perez.garcia@alumnos.com");
        when(repository.generarMatricula("Luis", "Pérez", "García"))
                .thenReturn("A202500008");
        when(mapper.entidadAResponse(alumno)).thenReturn(mock(AlumnoResponse.class));

        // Act
        service.actualizar(request, 6L);

        // Assert
        assertAll(
                () -> assertEquals("García", alumno.getApellidoMaterno()),
                () -> assertEquals("luis.perez.garcia@alumnos.com", alumno.getEmail()),
                () -> assertEquals("A202500008", alumno.getMatricula()),
                () -> verify(repository).generarEmail("Luis", "Pérez", "García"),
                () -> verify(repository).generarMatricula("Luis", "Pérez", "García"));
    }

    @Test void actualizar_mismosDatos_conservaIdentificadoresExistentes() {
        // Arrange
        Alumno alumno = Alumno.builder().id(4L).nombre("Luis").apellidoPaterno("Pérez")
                .apellidoMaterno("Díaz").email("luis.perez@alumnos.com").matricula("A202500005")
                .inscripciones(List.of()).build();
        AlumnoRequest request = new AlumnoRequest("Luis", "Pérez", "Díaz");
        when(repository.findById(4L)).thenReturn(Optional.of(alumno));
        when(mapper.entidadAResponse(alumno)).thenReturn(mock(AlumnoResponse.class));

        // Act
        service.actualizar(request, 4L);

        // Assert
        assertAll(
                () -> assertEquals("luis.perez@alumnos.com", alumno.getEmail()),
                () -> assertEquals("A202500005", alumno.getMatricula()),
                () -> verify(repository, never()).generarEmail(anyString(), anyString(), anyString()),
                () -> verify(repository, never()).generarMatricula(anyString(), anyString(), anyString()));
    }
    @Test void actualizar_idInexistente_lanzaRecursoNoEncontradoException() {
        // Arrange
        AlumnoRequest request = new AlumnoRequest("Ana", "López", "Ruiz");
        when(repository.findById(404L)).thenReturn(Optional.empty());

        // Act
        org.junit.jupiter.api.function.Executable accion = () -> service.actualizar(request, 404L);

        // Assert
        assertThrows(RecursoNoEncontradoException.class, accion);
        verify(repository, never()).generarEmail(anyString(), anyString(), anyString());
        verify(repository, never()).generarMatricula(anyString(), anyString(), anyString());
        verifyNoInteractions(mapper);
    }

    @Test void eliminar_conInscripciones_lanzaEntidadRelacionadaException() {
        // Arrange
        Alumno alumno = Alumno.builder().id(7L).nombre("Ana").apellidoPaterno("López")
                .apellidoMaterno("Ruiz").email("ana@alumnos.com").matricula("A202500009")
                .inscripciones(List.of()).build();
        when(repository.findById(7L)).thenReturn(Optional.of(alumno));
        when(inscripciones.existsByAlumnoId(7L)).thenReturn(true);

        // Act
        org.junit.jupiter.api.function.Executable accion = () -> service.eliminar(7L);

        // Assert
        assertThrows(EntidadRelacionadaException.class, accion);
        verify(repository, never()).delete(any(Alumno.class));
        verify(repository, never()).flush();
    }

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
