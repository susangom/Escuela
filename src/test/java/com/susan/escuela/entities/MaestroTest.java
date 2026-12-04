package com.susan.escuela.entities;

import com.susan.escuela.exceptions.DatoInvalidoException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MaestroTest {
    @Test void crear_datosValidos_retornaMaestroConDatosSinEspacios() {
        // Arrange
        // Act
        Maestro maestro = Maestro.crearMaestro(" Ana ", " Pérez ", " Ruiz ", " ANA@correo.com ", "5512345678");
        // Assert
        assertAll(() -> assertEquals("Ana", maestro.getNombre()), () -> assertEquals("ana@correo.com", maestro.getEmail()));
    }
    @Test void crear_emailVacio_lanzaDatoInvalidoException() {
        // Arrange
        // Act
        // Assert
        assertThrows(DatoInvalidoException.class, () -> Maestro.crearMaestro("Ana", "Pérez", "Ruiz", "", "5512345678"));
    }
    @Test void actualizar_datosValidos_actualizaCampos() {
        // Arrange
        Maestro maestro = Maestro.crearMaestro("Ana", "Pérez", "Ruiz", "ana@correo.com", "5512345678");
        // Act
        maestro.actualizar("Bea", "Díaz", "Paz", "BEA@correo.com", "5512345679");
        // Assert
        assertAll(() -> assertEquals("Bea", maestro.getNombre()), () -> assertEquals("bea@correo.com", maestro.getEmail()));
    }
    @Test void actualizar_telefonoInvalido_lanzaDatoInvalidoException() {
        // Arrange
        Maestro maestro = Maestro.crearMaestro("Ana", "Pérez", "Ruiz", "ana@correo.com", "5512345678");
        // Act
        // Assert
        assertThrows(DatoInvalidoException.class, () -> maestro.actualizar("Ana", "Pérez", "Ruiz", "ana@correo.com", "123"));
    }
}
