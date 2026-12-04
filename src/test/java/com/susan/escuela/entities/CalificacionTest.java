package com.susan.escuela.entities;

import com.susan.escuela.exceptions.DatoInvalidoException;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class CalificacionTest {
    @Test void crear_valorValido_retornaCalificacion() {
        // Arrange
        // Act
        Calificacion c = Calificacion.crear(Inscripcion.builder().build(), new BigDecimal("8.5"));
        // Assert
        assertEquals(new BigDecimal("8.5"), c.getCalificacion());
    }
    @Test void crear_valorNulo_lanzaDatoInvalidoException() {
        // Arrange
        // Act
        // Assert
        assertThrows(DatoInvalidoException.class, () -> Calificacion.crear(Inscripcion.builder().build(), null));
    }
    @Test void actualizar_valorValido_actualizaCalificacion() {
        // Arrange
        Calificacion c = Calificacion.builder().build(); BigDecimal valor = new BigDecimal("9.0");
        // Act
        c.actualizar(Inscripcion.builder().build(), valor);
        // Assert
        assertEquals(valor, c.getCalificacion());
    }
    @Test void actualizar_valorNulo_lanzaDatoInvalidoException() {
        // Arrange
        Calificacion c = Calificacion.builder().build();
        // Act
        // Assert
        assertThrows(DatoInvalidoException.class, () -> c.actualizar(Inscripcion.builder().build(), null));
    }
}
