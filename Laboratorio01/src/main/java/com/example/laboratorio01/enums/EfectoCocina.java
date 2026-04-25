package com.example.laboratorio01.enums;

public enum EfectoCocina {
    ATAQUE("Ataque"),
    DEFENSA("Defensa"),
    SIGILO("Sigilo"),
    ESTAMINA("Estamina"),
    CORAZONES("Corazones");

    private final String descripcion;

    EfectoCocina(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
