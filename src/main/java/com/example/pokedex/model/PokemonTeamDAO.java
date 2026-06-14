/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example.pokedex.model;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import jakarta.annotation.PostConstruct;

@Repository
public class PokemonTeamDAO {
    @Autowired
    DataSource dataSource;

    JdbcTemplate jdbc;
    
    @PostConstruct
    private void initialize() {
        jdbc = new JdbcTemplate(dataSource);
    }

    public void addPokemonToTeam(Integer teamId, Integer pokemonId) {
        String sql = "INSERT INTO pokemon_team (team_id, pokemon_id) VALUES (?, ?)";
        jdbc.update(sql, teamId, pokemonId);
    }
}
