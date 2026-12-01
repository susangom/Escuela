package com.susan.escuela.entities;

import com.susan.escuela.utils.StringCustomUtils;
import com.susan.escuela.utils.ValoresNumericosUtils;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "CALIFICACIONES")
@Getter
@Builder

public class Calificacion {

    @Id
    @Column(name = "ID_CALIFICACION")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCalificacion;

    //
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_INSCRIPCION", unique = true, nullable = false)
    private Inscripcion inscripcion;

    @Column(name = "CALIFICACION", nullable = false)
    private BigDecimal calificacion;

    @Builder.Default
    @Column(name = "FECHA_REGISTRO", nullable = false)
    private LocalDate fechaRegistro = LocalDate.now();

    public static Calificacion crearCalificacion(
            Long idCalificacion, Inscripcion inscripcion, BigDecimal calificacion
            ){

        return Calificacion.builder()
                .idCalificacion(idCalificacion)
                .inscripcion(inscripcion)
                .calificacion(calificacion)
                .fechaRegistro(LocalDate.now())
                .build();
    }

    public static  void validarCalificacion(
            Long idCalificacion, Inscripcion inscripcion, BigDecimal calificacion, LocalDate fechaRegistro){

        validarCalificacion(idCalificacion, inscripcion, calificacion, fechaRegistro);

        ValoresNumericosUtils.validarNumeroRequerido(idCalificacion, "La calificacion es requerida");
        StringCustomUtils.validarNoVacioGenerico(inscripcion, "La inscripcion es requerida");
        ValoresNumericosUtils.validarNumeroRequerido(calificacion, "La calificacion es requerida");
        StringCustomUtils.validarNoVacioGenerico(fechaRegistro, "La fecha de registro es requerida");

    }

    public void actualizarCalificacion(
            Long idCalificacion, Inscripcion inscripcion, BigDecimal calificacion, LocalDate fechaRegistro){

        validarCalificacion(idCalificacion, inscripcion, calificacion, fechaRegistro);

        this.idCalificacion = idCalificacion;
        this.inscripcion = inscripcion;
        this.calificacion = calificacion;
    }
}
