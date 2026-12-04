package com.susan.escuela.controllers;
class InscripcionControllerIT extends CrudControllerIT {
    @Override protected String recurso() { return "inscripciones"; }
    @Override protected String requestValido() { return "{\"idAlumno\":1,\"idGrupo\":1}"; }
}
