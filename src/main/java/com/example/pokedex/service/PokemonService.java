/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example.pokedex.service;

import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import com.example.pokedex.model.Pokemon;

import tools.jackson.databind.ObjectMapper;

/**
 *
 * @author Pichau
 */
@Service
public class PokemonService {
    private List<Pokemon> pokemons;

    public PokemonService() throws Exception {

        try {

            ObjectMapper mapper = new ObjectMapper();

            InputStream input =
                new ClassPathResource(
                    "/static/data/pokedex.json"
                ).getInputStream();

            Pokemon[] pokemonsArray =
                mapper.readValue(
                    input,
                    Pokemon[].class
                );

            pokemons =
                Arrays.asList(
                    pokemonsArray
                );

        } catch (Exception e) {

            throw new RuntimeException(e);

        }

    }

    public Pokemon buscarPorId(int id){

        return pokemons
            .stream()
            .filter(p -> p.getId() == id)
            .findFirst()
            .orElse(null);

    }

    public Pokemon buscarAnterior(int id) {
        if (id <= 1) {
            return null;
        }

        return buscarPorId(id - 1);
    }

    public Pokemon buscarProximo(int id) {
        return buscarPorId(id + 1);
    }
}
