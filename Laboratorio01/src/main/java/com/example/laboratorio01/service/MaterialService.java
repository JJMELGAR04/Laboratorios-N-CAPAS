package com.example.laboratorio01.service;

import org.springframework.stereotype.Service;

import com.example.laboratorio01.enums.GradoRareza;
import com.example.laboratorio01.model.Material;
import com.example.laboratorio01.repository.MaterialRepository;

import java.util.Comparator;
import java.util.List;

@Service
public class MaterialService {
    private final MaterialRepository materialRepository;

    public MaterialService(MaterialRepository materialRepository) {
        this.materialRepository = materialRepository;
    }

    public List<Material> obtenerTodos() {
        return materialRepository.obtenerTodos();
    }

    public List<Material> obtenerTodosOrdenadosPorPrecioDesc() {
        return materialRepository.obtenerTodos()
                .stream()
                .sorted(Comparator.comparingInt(Material::getPrecioRupias).reversed())
                .toList();
    }

    public Material obtenerMaterialMasCaro() {
        return materialRepository.obtenerTodos()
                .stream()
                .max(Comparator.comparingInt(Material::getPrecioRupias))
                .orElseThrow(() -> new IllegalStateException(
                        "[HYRULE-DB] ERROR: El catálogo está vacío."));
    }

    public List<Material> obtenerMaterialesLegendarios() {
        return materialRepository.obtenerTodos()
                .stream()
                .filter(m -> m.getGradoRareza() == GradoRareza.LEGENDARIO)
                .toList();
    }

    public List<String> obtenerUbicacionesDistintas() {
        return materialRepository.obtenerTodos()
                .stream()
                .map(Material::getUbicacion)
                .distinct()
                .sorted()
                .toList();
    }
}
