package com.susan.escuela.entities;

import com.susan.escuela.enums.DiaSemana;
import com.susan.escuela.exceptions.DatoInvalidoException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class HorarioTest {
    @Test void crear_horaInicioMenorQueHoraFin_retornaHorario() {
        // Arrange
        // Act
        Horario horario = Horario.crear(DiaSemana.LUNES, "08:00", "10:00");
        // Assert
        assertEquals("Lunes 08:00 - 10:00", horario.descripcionHorario());
    }
    @Test void crear_horaInicioMayorOIgualQueHoraFin_lanzaDatoInvalidoException() {
        // Arrange
        // Act
        // Assert
        assertThrows(DatoInvalidoException.class, () -> Horario.crear(DiaSemana.LUNES, "10:00", "08:00"));
    }
    @Test void actualizar_rangoValido_actualizaHorario() {
        // Arrange
        Horario horario = Horario.builder().build(); Grupo grupo = Grupo.builder().build();
        // Act
        horario.actualizar(grupo, DiaSemana.MARTES, "09:00", "11:00");
        // Assert
        assertEquals("Martes 09:00 - 11:00", horario.descripcionHorario());
    }
    @Test void actualizar_horaInicioMayorAHoraFin_lanzaDatoInvalidoException() {
        // Arrange
        Horario horario = Horario.builder().build();
        // Act
        // Assert
        assertThrows(DatoInvalidoException.class, () -> horario.actualizar(null, DiaSemana.LUNES, "10:00", "08:00"));
    }
}
