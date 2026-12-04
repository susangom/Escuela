package com.susan.escuela.entities;

import com.susan.escuela.utils.StringCustomUtils;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(
        name = "CALIFICACIONES",
        uniqueConstraints = @UniqueConstraint(
                name = "CALIFICACION_INSCRIPCION_UK",
                columnNames = {"ID_INSCRIPCION"}
        )
)
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Builder
public class Calificacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_CALIFICACION")
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "ID_INSCRIPCION",
            unique = true,
            nullable = false
    )
    private Inscripcion inscripcion;

    @Column(name = "CALIFICACION", nullable = false)
    private BigDecimal calificacion;

    @Builder.Default
    @Column(name = "FECHA_REGISTRO", nullable = false)
    private LocalDate fechaRegistro = LocalDate.now();


    public static Calificacion crear(
            Inscripcion inscripcion,
            BigDecimal calificacion) {

        validarDatos(inscripcion, calificacion);

        return Calificacion.builder()
                .inscripcion(inscripcion)
                .calificacion(calificacion)
                .fechaRegistro(LocalDate.now())
                .build();
    }


    public static void validarDatos(
            Inscripcion inscripcion,
            BigDecimal calificacion) {

        StringCustomUtils.validarNoVacioGenerico(
                inscripcion,
                "La inscripción es requerida"
        );

        StringCustomUtils.validarNoVacioGenerico(
                calificacion,
                "La calificación es requerida"
        );
    }


    public void actualizar(
            Inscripcion inscripcion,
            BigDecimal calificacion) {

        validarDatos(inscripcion, calificacion);

        this.inscripcion = inscripcion;
        this.calificacion = calificacion;
    }
}