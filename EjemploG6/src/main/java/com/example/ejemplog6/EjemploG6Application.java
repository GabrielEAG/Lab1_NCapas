package com.example.ejemplog6;

import com.example.ejemplog6.services.PokemonService;
import com.example.ejemplog6.services.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EjemploG6Application {

    public static void main(String[] args) {
        SpringApplication.run(EjemploG6Application.class, args);
    }

    @Bean
    public CommandLineRunner run(PokemonService pokemonService) {

        return args -> {

            System.out.println("=== FILTRO POR TIPO ===");
            pokemonService.filtrarPorTipo("Electrico")
                    .forEach(p -> System.out.println("[PKMN] Nombre: " + p.getNombre()
                            + " | Tipo: " + p.getTipo()
                            + " | Debilidades: " + p.getDebilidades()));

            System.out.println("=== FILTRO POR ZONA ===");
            pokemonService.filtrarPorZona("Bosque")
                    .forEach(p -> System.out.println("[PKMN] Nombre: " + p.getNombre()
                            + " | Tipo: " + p.getTipo()
                            + " | Debilidades: " + p.getDebilidades()));

            System.out.println("=== FILTRO POR DEBILIDAD ===");
            pokemonService.filtrarPorDebilidad("Agua")
                    .forEach(p -> System.out.println("[PKMN] Nombre: " + p.getNombre()
                            + " | Tipo: " + p.getTipo()
                            + " | Debilidades: " + p.getDebilidades()));

        };
    }
}


