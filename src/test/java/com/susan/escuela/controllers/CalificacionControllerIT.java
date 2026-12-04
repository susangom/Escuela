package com.susan.escuela.controllers;
class CalificacionControllerIT extends CrudControllerIT {
    @Override protected String recurso() { return "calificaciones"; }
    @Override protected String requestValido() { return "{\"id\":1,\"calificacion\":8.0}"; }
}
