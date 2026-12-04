package com.susan.escuela.entities;

import com.susan.escuela.exceptions.DatoInvalidoException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AlumnoTest {
    @Test void crear_datosValidos_retornaAlumnoConDatosSinEspacios() {
        // Arrange
        // Act
        Alumno alumno = Alumno.crear(" Ana ", " López ", " Ruiz ");
        // Assert
        assertAll(() -> assertEquals("Ana", alumno.getNombre()),
                () -> assertEquals("López", alumno.getApellidoPaterno()),
                () -> assertEquals("Ruiz", alumno.getApellidoMaterno()));
    }

    @Test void crear_nombreVacio_lanzaDatoInvalidoException() {
        // Arrange
        // Act
        // Assert
        assertThrows(DatoInvalidoException.class, () -> Alumno.crear(" ", "López", "Ruiz"));
    }

    @Test void cambioEnDatos_nombreDistinto_retornaTrue() {
        // Arrange
        Alumno alumno = alumno();
        // Act
        // Assert
        assertTrue(alumno.cambioEnDatos("Ana María", "López", "Ruiz"));
    }

    @Test void cambioEnDatos_mismosDatos_retornaFalse() {
        // Arrange
        Alumno alumno = alumno();
        // Act
        // Assert
        assertFalse(alumno.cambioEnDatos("Ana", "López", "Ruiz"));
    }

    @Test void cambioEnDatos_apellidoPaternoVacio_lanzaDatoInvalidoException() {
        // Arrange
        Alumno alumno = alumno();
        // Act
        // Assert
        assertThrows(DatoInvalidoException.class, () -> alumno.cambioEnDatos("Ana", " ", "Ruiz"));
    }

    @Test void asignarDatosAcademicos_datosValidos_asignaEmailEnMinusculasYMatriculaSinEspacios() {
        // Arrange
        Alumno alumno = alumno();
        // Act
        alumno.asignarDatosAcademicos(" ANA@ESCUELA.COM ", " A202500001 ");
        // Assert
        assertAll(() -> assertEquals("ana@escuela.com", alumno.getEmail()),
                () -> assertEquals("A202500001", alumno.getMatricula()));
    }

    @Test void asignarDatosAcademicos_matriculaDeLongitudDistintaA10_lanzaDatoInvalidoException() {
        // Arrange
        Alumno alumno = alumno();
        // Act
        // Assert
        assertThrows(DatoInvalidoException.class, () -> alumno.asignarDatosAcademicos("ana@escuela.com", "A1"));
    }

    @Test void actualizar_datosValidos_actualizaDatosPersonalesYAcademicos() {
        // Arrange
        Alumno alumno = alumno();
        // Act
        alumno.actualizar("Bea", "Díaz", "Paz", "BEA@ESCUELA.COM", "A202500002");
        // Assert
        assertAll(() -> assertEquals("Bea", alumno.getNombre()),
                () -> assertEquals("bea@escuela.com", alumno.getEmail()),
                () -> assertEquals("A202500002", alumno.getMatricula()));
    }

    @Test void actualizar_emailVacio_lanzaDatoInvalidoException() {
        // Arrange
        Alumno alumno = alumno();
        // Act
        // Assert
        assertThrows(DatoInvalidoException.class, () -> alumno.actualizar("Ana", "López", "Ruiz", " ", "A20250001"));
    }

    @Test void calcularPromedio_conNulosYValores_ignoraNulos() {
        // Arrange
        Calificacion c = Calificacion.builder().calificacion(new BigDecimal("8.00")).build();
        Inscripcion i1 = Inscripcion.builder().calificacion(null).build();
        Inscripcion i2 = Inscripcion.builder().calificacion(c).build();
        Alumno alumno = Alumno.builder().inscripciones(List.of(i1, i2)).build();
        // Act
        // Assert
        assertEquals(new BigDecimal("8.00"), alumno.calcularPromedio());
    }

    @Test void calcularPromedio_resultadoConDecimales_redondeaADosDecimalesHalfUp() {
        // Arrange
        Inscripcion i1 = Inscripcion.builder().calificacion(Calificacion.builder().calificacion(new BigDecimal("8.33")).build()).build();
        Inscripcion i2 = Inscripcion.builder().calificacion(Calificacion.builder().calificacion(new BigDecimal("8.34")).build()).build();
        Inscripcion i3 = Inscripcion.builder().calificacion(Calificacion.builder().calificacion(new BigDecimal("8.34")).build()).build();
        Alumno alumno = Alumno.builder().inscripciones(List.of(i1, i2, i3)).build();
        // Act
        // Assert
        assertEquals(new BigDecimal("8.34"), alumno.calcularPromedio());
    }

    @Test void calcularPromedio_sinCalificaciones_retornaCero() {
        // Arrange
        Alumno alumno = Alumno.builder().inscripciones(List.of()).build();
        // Act
        // Assert
        assertEquals(BigDecimal.ZERO, alumno.calcularPromedio());
    }

    private Alumno alumno() {
        return Alumno.builder().nombre("Ana").apellidoPaterno("López").apellidoMaterno("Ruiz")
                .email("ana@escuela.com").matricula("A202500001").inscripciones(List.of()).build();
    }
}
