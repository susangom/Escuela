package com.susan.escuela.controllers;
class AulaControllerIT extends CrudControllerIT {
    @Override protected String recurso() { return "aulas"; }
    @Override protected String requestValido() { return "{\"nombre\":\"Aula 101\",\"capacidad\":30}"; }
}
