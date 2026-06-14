/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example.pokedex.model;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PokemonTeamRepository extends CrudRepository<PokemonTeam, Integer> {
    List<PokemonTeam> findByTeamId(Integer teamId);

    void deleteByTeamIdAndPokemonId(Integer teamId, Integer pokemonId);
}
