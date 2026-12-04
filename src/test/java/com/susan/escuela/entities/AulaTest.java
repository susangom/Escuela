package com.susan.escuela.entities;

import com.susan.escuela.exceptions.DatoInvalidoException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AulaTest {
    @Test void crear_datosValidos_retornaAula() {
        // Arrange
        // Act
        Aula aula = Aula.crearAula("Aula 101", 30);
        // Assert
        assertAll(() -> assertEquals("Aula 101", aula.getNombre()), () -> assertEquals(30, aula.getCapacidad()));
    }
    @Test void crear_capacidadNoPositiva_lanzaDatoInvalidoException() {
        // Arrange
        // Act
        // Assert
        assertThrows(DatoInvalidoException.class, () -> Aula.crearAula("Aula 101", 0));
    }
    @Test void actualizar_datosValidos_actualizaCampos() {
        // Arrange
        Aula aula = Aula.crearAula("Aula 101", 30);
        // Act
        aula.actualizarAula("Aula 102", 25);
        // Assert
        assertAll(() -> assertEquals("Aula 102", aula.getNombre()), () -> assertEquals(25, aula.getCapacidad()));
    }
    @Test void actualizar_nombreVacio_lanzaDatoInvalidoException() {
        // Arrange
        Aula aula = Aula.crearAula("Aula 101", 30);
        // Act
        // Assert
        assertThrows(DatoInvalidoException.class, () -> aula.actualizarAula(" ", 30));
    }
}
