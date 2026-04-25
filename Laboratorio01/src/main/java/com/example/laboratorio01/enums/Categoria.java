package com.example.laboratorio01.enums;

public enum Categoria {
    COMIDA("Comida"),
    MINERAL("Mineral"),
    PARTE_DE_MONSTRUO("Parte de Monstruo"),
    PLANTA("Planta");

    private final String descripcion;

    Categoria(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
