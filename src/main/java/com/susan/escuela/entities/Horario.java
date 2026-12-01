package com.susan.escuela.entities;

import com.susan.escuela.enums.DiaSemana;
import com.susan.escuela.utils.StringCustomUtils;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "HORARIOS")
@NoArgsConstructor
@AllArgsConstructor
@Getter @Builder

public class Horario {

    @Id
    @Column(name = "ID_HORARIO")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_GRUPO")
    private Grupo grupo;

    @Enumerated(EnumType.STRING)
    @Column(name = "DIA", nullable = false, length = 15)
    private DiaSemana diaSemana;

    @Column(name = "HORA_INICIO", nullable = false, length = 15)
    private String horaInicio;

    @Column(name = "HORA_FIN", nullable = false, length = 5)
    private String horaFin;

    public static Horario crearHorario(
            DiaSemana diaSemana, String horaInicio, String horaFin
    ){
        validarHorario(diaSemana, horaInicio, horaFin);
        return Horario.builder()
                .horaInicio(horaInicio)
                .horaFin(horaFin).build();
    }

    public static void validarHorario(
            DiaSemana diaSemana, String horaInicio, String horaFin
    ){
        StringCustomUtils.validarNoVacioGenerico(diaSemana, "El Dia es requerido");
        StringCustomUtils.validarNoVacio(horaInicio, "El hora inicio es requerido");
        StringCustomUtils.validarNoVacio(horaFin, "El hora fin es requerido");
    }

    public void actualizarHorario(
            Grupo grupo, DiaSemana diaSemana, String horaInicio, String horaFin
    ){

        validarHorario(diaSemana, horaInicio, horaFin);

        this.grupo = grupo;
        diaSemana.getDescripcion();
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;

    }

}
