package com.susan.escuela.dto.Alumno;

import com.susan.escuela.dto.Calificacion.CalificacionResponse;
import com.susan.escuela.dto.Datos.DatosCalificacion;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import java.util.List;

@Schema(description = "Detalle de un Alumno")
public record AlumnoResponse(

        @Schema(description = "ID del alumno", example = "1")
        Long idAlumno,

        @Schema(description = "Nombre del alumno", example = "Susana")
        String nombre,

        @Schema(description = "Apellido paterno del alumno", example = "Gomez")
        String apellidoPaterno,

        @Schema(description = "Apellido materno del alumno", example = "Delgado")
        String apellidoMaterno,

        @Schema(description = "Email del alumno", example = "susi@hotmail.com")
        String email,

        @Schema(description = "Matricula del alumno", example = "3456778998")
        String matricula,

        @Schema(description = "Fecha Ingreso del alumno", example = "28/11/2026")
        LocalDate fechaIngreso,

        @Schema(description = "Datos calificacion")
        List<DatosCalificacion> datosCalificacion
) {}
