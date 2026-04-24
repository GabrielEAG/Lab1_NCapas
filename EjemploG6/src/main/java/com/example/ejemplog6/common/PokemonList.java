package com.example.ejemplog6.common;

import com.example.ejemplog6.domain.entities.Pokemon;
import com.example.ejemplog6.domain.entities.Producto;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;


@Component
public class PokemonList {
    private final List<Pokemon> pokemons;

    public PokemonList() {
        this.pokemons = new ArrayList<>();

        this.pokemons.add(Pokemon.builder()
                .Nombre("Picochu")
                .Tipo("Electrico")
                .Debilidades("Roca")
                .Zona("Kanto")
                .Region("Bosque")
                .build());

        this.pokemons.add(Pokemon.builder()
                .Nombre("Electabuzz")
                .Tipo("Electrico")
                .Debilidades("Roca")
                .Zona("Bosque")
                .Region("Kanto")
                .build());

        this.pokemons.add(Pokemon.builder()
                .Nombre("Dusknoir")
                .Tipo("Fantasma")
                .Debilidades("Fantasma")
                .Zona("Llanura")
                .Region("Sinnoh")
                .build());

        this.pokemons.add(Pokemon.builder()
                .Nombre("Charmander")
                .Tipo("Fuego")
                .Debilidades("Agua")
                .Zona("Cueva")
                .Region("Kanto")
                .build());
    }

    public List<Pokemon> getPokemons() {
        return pokemons;
    }
}
