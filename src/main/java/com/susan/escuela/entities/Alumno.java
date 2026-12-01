package com.susan.escuela.entities;

import com.susan.escuela.utils.StringCustomUtils;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ALUMNOS")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Builder

public class Alumno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_ALUMNO")
    private Long idAlumno;

    @Builder.Default
    @OneToMany(mappedBy = "alumno")
    private List<Inscripcion> inscripciones = new ArrayList<>();

    @Column(name = "NOMBRE", nullable = false, length = 50)
    private String nombreAlumno;

    @Column(name = "APELLIDO_PATERNO", nullable = false, length = 50)
    private String apellidoPaterno;

    @Column(name = "APELLIDO_MATERNO", nullable = false, length = 50)
    private String apellidoMaterno;

    @Column(name = "EMAIL", nullable = false, length = 100, unique = true)
    private String email;

    @Column(name = "MATRICULA", nullable = false, length = 10, unique = true)
    private String matricula;

    @Builder.Default
    @Column(name = "FECHA_INGRESO", nullable = false)
    private LocalDate fechaIngreso=LocalDate.now();

public static Alumno crearAlumno(
        String nombreAlumno, String apellidoPaterno,
        String apellidoMaterno, String email,
        String matricula, LocalDate fechaIngreso) {

    validarAlumno(nombreAlumno, apellidoPaterno, apellidoMaterno, email, matricula);

    return Alumno.builder()
            .nombreAlumno(nombreAlumno)
            .apellidoPaterno(apellidoPaterno)
            .apellidoMaterno(apellidoMaterno)
            .email(email)
            .matricula(matricula)
            .fechaIngreso(LocalDate.now())
            .build();
    }

    public static void validarAlumno(
            String nombreAlumno, String apellidoPaterno
    ,       String apellidoMaterno, String email, String matricula) {

        StringCustomUtils.validarNoVacio(nombreAlumno, "El nombreAlumno es requerido");
        StringCustomUtils.validarTamanio(nombreAlumno, 3, 50, "El nombreAlumno debe tener entre 3 y 50");

        StringCustomUtils.validarNoVacio(apellidoPaterno, "El apellido es requerido");
        StringCustomUtils.validarTamanio(apellidoPaterno, 3,50, "El apellido debe tener entre 3 y 50 caracteres");

        StringCustomUtils.validarNoVacio(apellidoMaterno, "El apellido es requerido");
        StringCustomUtils.validarTamanio(apellidoMaterno, 3, 50, "El apellido debe tener entre 3 y 50 caracteres");

        StringCustomUtils.validarNoVacio(email, "El email es requerido");
        StringCustomUtils.validarTamanio(email, 10, 50, "El email debe tener entre 10 y 50 caracteres");

        StringCustomUtils.validarNoVacio(matricula, "El matricula es requerido");
        StringCustomUtils.validarTamanio(matricula, 10, 10, "El matricula debe tener 10 caracteres");


    }

    public void actualizarAlumno(
            String nombreAlumno, String apellidoPaterno,
            String apellidoMaterno, String email, String matricula){

    validarAlumno(nombreAlumno, apellidoPaterno, apellidoMaterno, email, matricula);

    this.nombreAlumno = nombreAlumno;
    this.apellidoPaterno = apellidoPaterno;
    this.apellidoMaterno = apellidoMaterno;
    this.email = email;
    this.matricula = matricula;

    }

}
