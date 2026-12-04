package com.susan.escuela.entities;

import jakarta.persistence.*;
import com.susan.escuela.exceptions.DatoInvalidoException;
import com.susan.escuela.utils.StringCustomUtils;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "GRUPOS", uniqueConstraints = @UniqueConstraint(
        name = "GRUPO_CU_MA_AU_PE_UK",
        columnNames = { "ID_CURSO", "ID_MAESTRO", "ID_AULA", "PERIODO" }))

@AllArgsConstructor
@NoArgsConstructor
@Builder @Getter

public class Grupo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_GRUPO")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_CURSO", nullable = false)
    private Curso curso;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_MAESTRO", nullable = false)
    private Maestro maestro;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_AULA", nullable = false)
    private Aula aula;

    @Column(name = "PERIODO", length = 20, nullable = false)
    private String periodo;

    @Builder.Default
    @OneToMany(mappedBy = "grupo", fetch = FetchType.LAZY)
    private List<Horario> horarios = new ArrayList<>();

    @Builder.Default
    @OneToMany(mappedBy = "grupo", fetch = FetchType.LAZY)
    private List<Inscripcion> inscripciones = new ArrayList<>();


    public void actualizar(Curso curso, Maestro maestro, Aula aula, String periodo) {
        validarDatos(curso, maestro, aula, periodo);
        this.curso = curso;
        this.maestro = maestro;
        this.aula = aula;
        this.periodo = periodo.trim();
    }

    public static Grupo crear(String periodo, Curso matemáticasI, Maestro maestro, Aula aula) {

        validarDatos(matemáticasI, maestro, aula, periodo);
        return Grupo.builder()
                .curso(matemáticasI)
                .maestro(maestro)
                .aula(aula)
                .periodo(periodo.trim())
                .build();
    }

    private static void validarDatos(Curso curso, Maestro maestro, Aula aula, String periodo) {
        StringCustomUtils.validarNoVacioGenerico(curso, "El curso es requerido");
        StringCustomUtils.validarNoVacioGenerico(maestro, "El maestro es requerido");
        StringCustomUtils.validarNoVacioGenerico(aula, "El aula es requerida");
        StringCustomUtils.validarNoVacio(periodo, "El periodo es requerido");
        if (!periodo.trim().matches("^\\d{4}-(0[1-9]|1[0-2])$")) {
            throw new DatoInvalidoException("El periodo debe tener el formato yyyy-MM, por ejemplo 2026-01");
        }
    }

    public void asignarCurso(Curso curso){
        //validar datos

        this.curso= curso;
    }

    public void asignarMaestro(Maestro maestro){
        //validar datos

        this.maestro= maestro;
    }

    public void asignarAula(Aula aula){

        this.aula=aula;
    }
}
