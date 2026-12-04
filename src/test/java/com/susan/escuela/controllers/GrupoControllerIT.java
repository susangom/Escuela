package com.susan.escuela.controllers;
class GrupoControllerIT extends CrudControllerIT {
    @Override protected String recurso() { return "grupos"; }
    @Override protected String requestValido() { return "{\"idCurso\":1,\"idMaestro\":1,\"idAula\":1,\"periodo\":\"2026-01\"}"; }
}
