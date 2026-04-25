package com.example.laboratorio01.repository;

import org.springframework.stereotype.Repository;

import com.example.laboratorio01.enums.Categoria;
import com.example.laboratorio01.enums.EfectoCocina;
import com.example.laboratorio01.enums.GradoRareza;
import com.example.laboratorio01.model.Material;

import java.util.List;


@Repository
public class MaterialRepository {
    private final List<Material> catalogo;

    public MaterialRepository() {
        this.catalogo = inicializarCatalogo();
    }

    public List<Material> obtenerTodos() {
        return List.copyOf(catalogo);
    }

    private List<Material> inicializarCatalogo() {
        return List.of(

                Material.builder()
                        .nombre("Ámbar Rojo")
                        .categoria(Categoria.MINERAL)
                        .efectoCocina(EfectoCocina.DEFENSA)
                        .precioRupias(30)
                        .ubicacion("Cordillera de Hebra")
                        .gradoRareza(GradoRareza.POCO_COMUN)
                        .build(),

                Material.builder()
                        .nombre("Opal")
                        .categoria(Categoria.MINERAL)
                        .efectoCocina(EfectoCocina.ESTAMINA)
                        .precioRupias(60)
                        .ubicacion("Desierto Gerudo")
                        .gradoRareza(GradoRareza.RARO)
                        .build(),

                Material.builder()
                        .nombre("Zafiro Estelar")
                        .categoria(Categoria.MINERAL)
                        .efectoCocina(EfectoCocina.ATAQUE)
                        .precioRupias(260)
                        .ubicacion("Cima del Monte Lanayru")
                        .gradoRareza(GradoRareza.LEGENDARIO)
                        .build(),

                Material.builder()
                        .nombre("Diamante")
                        .categoria(Categoria.MINERAL)
                        .efectoCocina(EfectoCocina.DEFENSA)
                        .precioRupias(500)
                        .ubicacion("Minas de Akkala")
                        .gradoRareza(GradoRareza.LEGENDARIO)
                        .build(),

                Material.builder()
                        .nombre("Roca de Pedernal")
                        .categoria(Categoria.MINERAL)
                        .efectoCocina(EfectoCocina.ATAQUE)
                        .precioRupias(10)
                        .ubicacion("Llanuras de Hyrule")
                        .gradoRareza(GradoRareza.COMUN)
                        .build(),

                Material.builder()
                        .nombre("Pimienta Ardiente")
                        .categoria(Categoria.PLANTA)
                        .efectoCocina(EfectoCocina.ESTAMINA)
                        .precioRupias(10)
                        .ubicacion("Volcán de Eldin")
                        .gradoRareza(GradoRareza.COMUN)
                        .build(),

                Material.builder()
                        .nombre("Planta Eléctrica")
                        .categoria(Categoria.PLANTA)
                        .efectoCocina(EfectoCocina.ATAQUE)
                        .precioRupias(18)
                        .ubicacion("Llanura de Akkala")
                        .gradoRareza(GradoRareza.POCO_COMUN)
                        .build(),

                Material.builder()
                        .nombre("Bayas de Silencio")
                        .categoria(Categoria.PLANTA)
                        .efectoCocina(EfectoCocina.SIGILO)
                        .precioRupias(12)
                        .ubicacion("Bosque de Korok")
                        .gradoRareza(GradoRareza.POCO_COMUN)
                        .build(),

                Material.builder()
                        .nombre("Flor de la Noche Eterna")
                        .categoria(Categoria.PLANTA)
                        .efectoCocina(EfectoCocina.CORAZONES)
                        .precioRupias(40)
                        .ubicacion("Llanos de Faron")
                        .gradoRareza(GradoRareza.RARO)
                        .build(),

                Material.builder()
                        .nombre("Manzana")
                        .categoria(Categoria.COMIDA)
                        .efectoCocina(EfectoCocina.CORAZONES)
                        .precioRupias(3)
                        .ubicacion("Llanuras de Hyrule")
                        .gradoRareza(GradoRareza.COMUN)
                        .build(),

                Material.builder()
                        .nombre("Seta Endura")
                        .categoria(Categoria.COMIDA)
                        .efectoCocina(EfectoCocina.ESTAMINA)
                        .precioRupias(20)
                        .ubicacion("Bosque de Korok")
                        .gradoRareza(GradoRareza.POCO_COMUN)
                        .build(),

                Material.builder()
                        .nombre("Leche de Lon Lon")
                        .categoria(Categoria.COMIDA)
                        .efectoCocina(EfectoCocina.CORAZONES)
                        .precioRupias(5)
                        .ubicacion("Rancho Lon Lon")
                        .gradoRareza(GradoRareza.COMUN)
                        .build()
        );
    }
}
