package com.susan.escuela.controllers;
class CursoControllerIT extends CrudControllerIT {
    @Override protected String recurso() { return "cursos"; }
    @Override protected String requestValido() { return "{\"nombre\":\"Matemáticas I\",\"descripcion\":\"Fundamentos básicos del curso\",\"creditos\":6}"; }
}
