package com.susan.escuela.controllers;
class HorarioControllerIT extends CrudControllerIT {
    @Override protected String recurso() { return "horarios"; }
    @Override protected String requestValido() { return "{\"idGrupo\":1,\"dia\":\"Lunes\",\"horaInicio\":\"08:00\",\"horaFin\":\"10:00\"}"; }
}
