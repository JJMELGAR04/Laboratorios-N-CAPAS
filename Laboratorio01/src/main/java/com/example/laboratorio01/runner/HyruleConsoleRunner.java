package com.example.laboratorio01.runner;

import com.example.laboratorio01.model.Material;
import com.example.laboratorio01.service.MaterialService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class HyruleConsoleRunner implements CommandLineRunner {

    private static final String TAG = "[HYRULE-DB]";

    private final MaterialService materialService;

    public HyruleConsoleRunner(MaterialService materialService) {
        this.materialService = materialService;
    }

    @Override
    public void run(String... args) {

        System.out.println("\n=== CATÁLOGO COMPLETO ===");
        materialService.obtenerTodos().forEach(m ->
                System.out.println(TAG + " Nombre: " + m.getNombre() +
                        " | Categoría: " + m.getCategoria().getDescripcion() +
                        " | Precio: " + m.getPrecioRupias() + " Rupias")
        );

        System.out.println("\n=== ORDENADOS POR PRECIO (mayor a menor) ===");
        materialService.obtenerTodosOrdenadosPorPrecioDesc().forEach(m ->
                System.out.println(TAG + " " + m.getNombre() +
                        " - " + m.getPrecioRupias() + " Rupias")
        );

        System.out.println("\n=== MATERIAL MÁS CARO ===");
        Material masCaro = materialService.obtenerMaterialMasCaro();
        System.out.println(TAG + " " + masCaro.getNombre() +
                " - " + masCaro.getPrecioRupias() + " Rupias");

        System.out.println("\n=== MATERIALES LEGENDARIOS ===");
        materialService.obtenerMaterialesLegendarios().forEach(m ->
                System.out.println(TAG + " " + m.getNombre() +
                        " | " + m.getUbicacion())
        );

        System.out.println("\n=== UBICACIONES ÚNICAS ===");
        materialService.obtenerUbicacionesDistintas().forEach(u ->
                System.out.println(TAG + " " + u)
        );
    }
}
