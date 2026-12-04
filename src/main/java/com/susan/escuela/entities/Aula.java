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
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "AULAS")
@Getter @Builder

public class Aula {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_AULA")
    private Long id;

    @OneToMany(mappedBy = "aula")
    private List<Grupo> grupos;

    @Column(name = "NOMBRE", nullable = false, length = 30, unique = true)
    private String nombre;

    @Column(name = "CAPACIDAD", nullable = false)
    private Integer capacidad;

    public static Aula crearAula(
            String nombre, Integer capacidad){
        validarAula(nombre, capacidad);

        return Aula.builder()
                .nombre(nombre)
                .capacidad(capacidad)
                .build();
    }

    public static void validarAula(String nombre, Integer capacidad){

        StringCustomUtils.validarNoVacio(nombre, "El nombre es requerido");
        StringCustomUtils.validarTamanio(nombre, 1, 10, "El nombre debe tener entre 3 y 50 caracteres");
        ValoresNumericosUtils.validarNumeroRequerido(capacidad, "Capacidad es requerido");
        ValoresNumericosUtils.validarEnteroPositivo(capacidad, "Capacidad debe ser mayor que 0");

    }

    public void actualizarAula(String nombre, Integer capacidad){
        validarAula(nombre, capacidad);

        this.nombre = nombre.trim();
        this.capacidad = capacidad;


    }

}
