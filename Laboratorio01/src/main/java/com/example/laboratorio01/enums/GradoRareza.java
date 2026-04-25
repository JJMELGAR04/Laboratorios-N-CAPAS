package com.example.laboratorio01.enums;

public enum GradoRareza {
    COMUN("Común"),
    POCO_COMUN("Poco Común"),
    RARO("Raro"),
    LEGENDARIO("Legendario");

    private final String descripcion;

    GradoRareza(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
