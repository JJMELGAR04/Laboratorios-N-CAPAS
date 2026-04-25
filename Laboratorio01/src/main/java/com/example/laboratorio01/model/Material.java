package com.example.laboratorio01.model;

import com.example.laboratorio01.enums.Categoria;
import com.example.laboratorio01.enums.GradoRareza;
import com.example.laboratorio01.enums.EfectoCocina;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@Builder
@ToString
public class Material {
    private final String nombre;
    private final Categoria categoria;
    private final EfectoCocina efectoCocina;
    private final int precioRupias;
    private final String ubicacion;
    private final GradoRareza gradoRareza;
}
