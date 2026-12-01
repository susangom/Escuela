package com.susan.escuela.entities;

import com.susan.escuela.utils.StringCustomUtils;
import com.susan.escuela.utils.ValoresNumericosUtils;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "CURSOS")
@NoArgsConstructor
@AllArgsConstructor
@Getter @Builder

public class Curso {

    @Id
    @Column(name = "ID_CURSO")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "curso")
    private List<Grupo> grupos;

    @Column(name = "NOMBRE", nullable = false, length = 100, unique = true)
    private String nombreCurso;

    @Column(name = "DESCRIPCION", length = 200 )
    private String descripcion;

    @Column(name = "CREDITOS", nullable = false)
    private Integer creditos;

    public static Curso crearCurso(
            String nombreCurso, String descripcion, Integer creditos) {

        validarCurso(nombreCurso, descripcion, creditos);

    return Curso.builder()
            .nombreCurso(nombreCurso)
            .descripcion(descripcion)
            .creditos(creditos)
            .build();
    }

    public static void validarCurso(
            String nombreCurso, String descripcion, Integer creditos
    ){
        StringCustomUtils.validarNoVacio(nombreCurso, "El nombre es requerido");
        StringCustomUtils.validarTamanio(nombreCurso, 10,100,"El nombre debe tener entre 10 y 100 caracteres");

        StringCustomUtils.validarNoVacio(descripcion, "El descripcion es requerido");
        StringCustomUtils.validarTamanio(descripcion, 30, 200, "El descripcion debe tener minimo 30 caracteres");

        ValoresNumericosUtils.validarNumeroRequerido(creditos, "Los creditos son requeridos");
        ValoresNumericosUtils.validarEnteroPositivo(creditos, "Creditos debe ser positivo");

    }

    public void actualizarCurso(
            String nombreCurso, String descripcion, Integer creditos
    ) {
        validarCurso(nombreCurso, descripcion, creditos);

        this.nombreCurso = nombreCurso;
        this.descripcion = descripcion;
        this.creditos = creditos;

    }

}
