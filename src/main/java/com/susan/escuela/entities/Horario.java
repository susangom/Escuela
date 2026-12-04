package com.susan.escuela.entities;

import com.susan.escuela.enums.DiaSemana;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import com.susan.escuela.exceptions.DatoInvalidoException;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

@Entity
@Table(name = "HORARIOS")
@NoArgsConstructor
@AllArgsConstructor
@Getter @Builder

    public class Horario {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        @Column(name = "ID_HORARIO")
        private Long id;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "ID_GRUPO", nullable = false)
        private Grupo grupo;

        @Enumerated(EnumType.STRING)
        @Column(name = "DIA", nullable = false)
        private DiaSemana diaSemana;

        @Column(name = "HORA_INICIO", length = 5, nullable = false)
        private String horaInicio;

        @Column(name = "HORA_FIN", length = 5, nullable = false)
        private String horaFin;

        private static void validarDatos(DiaSemana dia, String horaInicio, String horaFin) {
            if (dia == null || horaInicio == null || horaFin == null) {
                throw new DatoInvalidoException("El día y las horas son requeridos");
            }
            try {
                LocalTime inicio = LocalTime.parse(horaInicio);
                LocalTime fin = LocalTime.parse(horaFin);
                if (!fin.isAfter(inicio)) {
                    throw new DatoInvalidoException("La hora de fin debe ser posterior a la hora de inicio");
                }
            } catch (DateTimeParseException ex) {
                throw new DatoInvalidoException("Las horas deben tener formato HH:mm");
            }
        }

        public void asignarDatosGrupo(Grupo grupo){
            if (grupo == null) {
                throw new DatoInvalidoException("El grupo es requerido");
            }
            this.grupo= grupo;
        }
        public static Horario crear(DiaSemana dia, String horaInicio, String horaFin) {
        validarDatos(dia, horaInicio, horaFin);
        return Horario.builder()
                .diaSemana(dia)
                .horaInicio(horaInicio)
                .horaFin(horaFin)
                .build();
    }

        public void actualizar(Grupo grupo, DiaSemana dia, String horaInicio, String horaFin) {
            validarDatos(dia, horaInicio, horaFin);
            if (grupo == null) {
                throw new DatoInvalidoException("El grupo es requerido");
            }
            this.grupo = grupo;
            this.diaSemana = dia;
            this.horaInicio = horaInicio;
            this.horaFin = horaFin;
        }

        public String obtenerHorario() {
            return String.join(" ",
                    this.getDiaSemana().getDescripcion(),
                    this.getHoraInicio(),
                    this.getHoraFin());
        }

        public String descripcionHorario() {
            return diaSemana.getDescripcion() + " " + horaInicio + " - " + horaFin;
        }
    }


