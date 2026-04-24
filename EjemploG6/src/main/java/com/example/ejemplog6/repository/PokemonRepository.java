package com.example.ejemplog6.repository;

import com.example.ejemplog6.common.PokemonList;
import com.example.ejemplog6.domain.entities.Pokemon;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class PokemonRepository {
    private final PokemonList pokemonList;

    public List<Pokemon> getPokemons() {
        return pokemonList.getPokemons();
    }
}
