package com.susan.escuela.entities;

import com.susan.escuela.exceptions.DatoInvalidoException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CursoTest {
    @Test void crear_datosValidos_retornaCurso() {
        // Arrange
        // Act
        Curso curso = Curso.crear("Matemáticas", "Fundamentos del curso", 6);
        // Assert
        assertAll(() -> assertEquals("Matemáticas", curso.getNombre()), () -> assertEquals(6, curso.getCreditos()));
    }
    @Test void crear_creditosNoPositivos_lanzaDatoInvalidoException() {
        // Arrange
        // Act
        // Assert
        assertThrows(DatoInvalidoException.class, () -> Curso.crear("Matemáticas", "Fundamentos del curso", 0));
    }
    @Test void actualizar_datosValidos_actualizaCampos() {
        // Arrange
        Curso curso = Curso.crear("Matemáticas", "Fundamentos del curso", 6);
        // Act
        curso.actualizar("Álgebra", "Fundamentos algebraicos", 5);
        // Assert
        assertAll(() -> assertEquals("Álgebra", curso.getNombre()), () -> assertEquals(5, curso.getCreditos()));
    }
    @Test void actualizar_nombreVacio_lanzaDatoInvalidoException() {
        // Arrange
        Curso curso = Curso.crear("Matemáticas", "Fundamentos del curso", 6);
        // Act
        // Assert
        assertThrows(DatoInvalidoException.class, () -> curso.actualizar(" ", "Fundamentos del curso", 6));
    }
}
