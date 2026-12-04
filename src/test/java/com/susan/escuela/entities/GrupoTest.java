package com.susan.escuela.entities;

import com.susan.escuela.exceptions.DatoInvalidoException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class

GrupoTest {
    @Test void crear_datosValidos_retornaGrupo() {
        // Arrange
        Curso curso = Curso.builder().nombre("Matemáticas").build(); Maestro maestro = Maestro.builder().nombre("Ana").build(); Aula aula = Aula.builder().nombre("101").build();
        // Act
        Grupo grupo = Grupo.crear("2026-01", curso, maestro, aula);
        // Assert
        assertAll(() -> assertEquals("2026-01", grupo.getPeriodo()),
                () -> assertSame(curso, grupo.getCurso()),
                () -> assertSame(maestro, grupo.getMaestro()),
                () -> assertSame(aula, grupo.getAula()));
    }
    @Test void crear_periodoNulo_lanzaDatoInvalidoException() {
        // Arrange
        // Act
        // Assert
        Curso curso = Curso.builder().build(); Maestro maestro = Maestro.builder().build(); Aula aula = Aula.builder().build();
        assertThrows(DatoInvalidoException.class, () -> Grupo.crear(null, curso, maestro, aula));
    }
    @Test void actualizar_datosValidos_actualizaCampos() {
        // Arrange
        Curso curso = Curso.builder().build(); Maestro maestro = Maestro.builder().build(); Aula aula = Aula.builder().build();
        Grupo grupo = Grupo.builder().periodo("2026-01").build();
        // Act
        grupo.actualizar(curso, maestro, aula, "2026-02");
        // Assert
        assertAll(() -> assertEquals("2026-02", grupo.getPeriodo()),
                () -> assertSame(curso, grupo.getCurso()),
                () -> assertSame(maestro, grupo.getMaestro()),
                () -> assertSame(aula, grupo.getAula()));
    }
    @Test void actualizar_periodoVacio_lanzaDatoInvalidoException() {
        // Arrange
        Grupo grupo = Grupo.builder().periodo("2026-01").curso(Curso.builder().build())
                .maestro(Maestro.builder().build()).aula(Aula.builder().build()).build();
        // Act
        // Assert
        assertThrows(DatoInvalidoException.class, () -> grupo.actualizar(null, null, null, ""));
    }

    @Test void crear_periodoConMesInvalido_lanzaDatoInvalidoException() {
        // Arrange
        Curso curso = Curso.builder().build(); Maestro maestro = Maestro.builder().build(); Aula aula = Aula.builder().build();
        // Act
        // Assert
        assertThrows(DatoInvalidoException.class, () -> Grupo.crear("2026-13", curso, maestro, aula));
    }
}
