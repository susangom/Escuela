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
    private String nombre;

    @Column(name = "DESCRIPCION", length = 200 )
    private String descripcion;

    @Column(name = "CREDITOS", nullable = false)
    private Integer creditos;

    public static Curso crear(
            String nombre, String descripcion, Integer creditos) {

        validarDatos(nombre, descripcion, creditos);

    return Curso.builder()
            .nombre(nombre)
            .descripcion(descripcion)
            .creditos(creditos)
            .build();
    }

    public static void validarDatos(
            String nombre, String descripcion, Integer creditos
    ){
        StringCustomUtils.validarNoVacio(nombre, "El nombre es requerido");
        StringCustomUtils.validarTamanio(nombre, 1,100,"El nombre debe tener entre 10 y 100 caracteres");

        StringCustomUtils.validarNoVacio(descripcion, "El descripcion es requerido");
        StringCustomUtils.validarTamanio(descripcion, 1, 200, "El descripcion debe tener minimo 30 caracteres");

        ValoresNumericosUtils.validarNumeroRequerido(creditos, "Los creditos son requeridos");
        ValoresNumericosUtils.validarEnteroPositivo(creditos, "Creditos debe ser positivo");

    }

    public void actualizar(
            String nombre, String descripcion, Integer creditos
    ) {
        validarDatos(nombre, descripcion, creditos);

        this.nombre = nombre;
        this.descripcion = descripcion;
        this.creditos = creditos;

    }

}
