package com.susan.escuela.entities;

import com.susan.escuela.enums.DiaSemana;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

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

        private static void validarDatos(String nombre, String apellidoPaterno) {

        }

        public void asignarDatosGrupo(Grupo grupo){

            this.grupo= grupo;
        }
        public static Horario crear(DiaSemana dia, String horaInicio, String horaFin) {

        return Horario.builder()
                .diaSemana(dia)
                .horaInicio(horaInicio)
                .horaFin(horaFin)
                .build();
    }

        public void actualizar(Grupo grupo, DiaSemana dia, String horaInicio, String horaFin) {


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


