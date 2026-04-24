package com.example.ejemplog6.services;

import com.example.ejemplog6.domain.entities.Pokemon;
import com.example.ejemplog6.repository.PokemonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PokemonService {

    private final PokemonRepository pokemonRepository;

    public List<Pokemon> filtrarPorTipo(String tipo) {
        List<Pokemon> lista = pokemonRepository.getPokemons();

        List<Pokemon> filtrados = lista.stream()
                .filter(p -> p.getTipo().equalsIgnoreCase(tipo))
                .toList();

        return filtrados;
    }

    public List<Pokemon> filtrarPorZona(String zona) {
        List<Pokemon> lista = pokemonRepository.getPokemons();

        List<Pokemon> filtrados = lista.stream()
                .filter(p -> p.getZona().equalsIgnoreCase(zona))
                .toList();

        return filtrados;
    }

    public List<Pokemon> filtrarPorDebilidad(String debilidad) {
        List<Pokemon> lista = pokemonRepository.getPokemons();

        List<Pokemon> filtrados = lista.stream()
                .filter(p -> p.getDebilidades().equalsIgnoreCase(debilidad))
                .toList();

        return filtrados;
    }
}