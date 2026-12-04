package com.susan.escuela.controllers;
class AlumnoControllerIT extends CrudControllerIT {
    @Override protected String recurso() { return "alumnos"; }
    @Override protected String requestValido() {
        return "{\"nombre\":\"Ana\",\"apellidoPaterno\":\"Pérez\",\"apellidoMaterno\":\"Ruiz\"}"; }
}
