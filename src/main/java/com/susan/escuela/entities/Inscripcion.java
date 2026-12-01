package com.susan.escuela.entities;

import com.susan.escuela.utils.StringCustomUtils;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "INSCRIPCIONES", uniqueConstraints = @UniqueConstraint(
        name = "INSCRIPCION_ALU_GRU_UK",
        columnNames = {"ID_ALUMNO","ID_GRUPO"}
))
@Getter
@Builder

public class Inscripcion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_INSCRIPCION")
    private Long id;

    @OneToOne(mappedBy = "inscripcion")
    private Calificacion calificacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_ALUMNO", nullable = false)
    private Alumno alumno;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_GRUPO", nullable = false)
    private Grupo grupo;

    @Column(name = "FECHA_INSCRIPCION", nullable = false)
    private LocalDate fechaInscripcion;

    public static Inscripcion crearInscripcion(
            Alumno alumno,Grupo grupo
    ){
        return Inscripcion.builder()
                .alumno(alumno)
                .grupo(grupo)
                .fechaInscripcion(LocalDate.now()).build();
    }

    public static void validarInscripcion(Long idInscripcion, Alumno alumno, Grupo grupo){

        StringCustomUtils.validarNoVacioGenerico(idInscripcion, "El ID es requerido");
        StringCustomUtils.validarNoVacioGenerico(alumno, "El Alumno es requerido");
        StringCustomUtils.validarNoVacioGenerico(grupo, "El Curso es requerido");
    }

    public void actualizarInscripcion(Long idInscripcion, Alumno alumno, Grupo grupo){

        validarInscripcion(idInscripcion, alumno, grupo);
        this.alumno = alumno;
        this.grupo = grupo;
    }
}
