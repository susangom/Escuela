package com.susan.escuela.controllers;
class MaestroControllerIT extends CrudControllerIT {
    @Override protected String recurso() { return "maestros"; }
    @Override protected String requestValido() { return "{\"nombre\":\"Ana\",\"apellidoPaterno\":\"Pérez\",\"apellidoMaterno\":\"Ruiz\",\"email\":\"ana@example.com\",\"telefono\":\"5512345678\"}"; }
}
