package com.susan.escuela.entities;

import com.susan.escuela.exceptions.DatoInvalidoException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InscripcionTest {
    @Test void crear_alumnoYGrupoValidos_retornaInscripcionConFechaDeHoy() {
        // Arrange
        Alumno alumno = Alumno.builder().build(); Grupo grupo = Grupo.builder().build();
        // Act
        Inscripcion inscripcion = Inscripcion.crear(alumno, grupo);
        // Assert
        assertEquals(java.time.LocalDate.now(), inscripcion.getFechaInscripcion());
    }
    @Test void crear_alumnoNulo_lanzaDatoInvalidoException() {
        // Arrange
        // Act
        // Assert
        assertThrows(DatoInvalidoException.class, () -> Inscripcion.crear(null, Grupo.builder().build()));
    }
    @Test void actualizar_datosValidos_actualizaRelaciones() {
        // Arrange
        Alumno alumno = Alumno.builder().build(); Grupo grupo = Grupo.builder().build(); Inscripcion i = Inscripcion.builder().build();
        // Act
        i.actualizar(alumno, grupo);
        // Assert
        assertAll(() -> assertSame(alumno, i.getAlumno()), () -> assertSame(grupo, i.getGrupo()));
    }
    @Test void actualizar_grupoNulo_lanzaDatoInvalidoException() {
        // Arrange
        Inscripcion i = Inscripcion.builder().build();
        // Act
        // Assert
        assertThrows(DatoInvalidoException.class, () -> i.actualizar(Alumno.builder().build(), null));
    }
}
