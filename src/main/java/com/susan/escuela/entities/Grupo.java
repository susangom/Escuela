package com.susan.escuela.entities;

import com.susan.escuela.utils.StringCustomUtils;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "GRUPOS", uniqueConstraints = @UniqueConstraint(
        name = "GRUPO_CU_MA_AU_PE_UK",
        columnNames = {"ID_CURSO","ID_MAESTRO","ID_AULA","PERIODO"}
))
@AllArgsConstructor
@NoArgsConstructor
@Getter @Builder

public class Grupo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_GRUPO")
    private Long id;

    @OneToMany(mappedBy = "grupo")
    private List<Inscripcion> inscripciones;

    @OneToMany(mappedBy = "grupo")
    private List<Horario> horarios;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_CURSO", nullable = false)
    private Curso curso;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_MAESTRO", nullable = false)
    private Maestro maestro;

    @ManyToOne(fetch =  FetchType.LAZY)
    @JoinColumn(name = "ID_AULA", nullable = false)
    private Aula aula;

    @Column(name = "PERIODO", nullable = false, length = 20)
    private String periodo;



    public static Grupo crearGrupo(
            Maestro maestro, Curso curso, Aula aula, String periodo
    ){
        return Grupo.builder()
                .maestro(maestro)
                .curso(curso)
                .aula(aula)
                .periodo(periodo).build();
    }

    public static void validarDatos(
            Curso curso, Maestro maestro, Aula aula, String periodo
    ){
        StringCustomUtils.validarNoVacioGenerico(curso, "El curso es requerido");
        StringCustomUtils.validarNoVacioGenerico(maestro, "El maestro es requerido");
        StringCustomUtils.validarNoVacioGenerico(aula, "El aula es requerido");
        StringCustomUtils.validarNoVacioGenerico(periodo, "El periodo es requerido");
    }

    public void actualizarDatos(
            Curso curso, Maestro maestro, Aula aula,String periodo
    ){
        validarDatos(curso, maestro, aula, periodo);

        this.curso = curso;
        this.maestro = maestro;
        this.aula = aula;
        this.periodo = periodo;

    }

}
