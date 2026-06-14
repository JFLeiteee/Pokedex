package com.example.pokedex.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.pokedex.model.PokemonTeam;
import com.example.pokedex.model.PokemonTeamRepository;
import com.example.pokedex.model.User;
import com.example.pokedex.model.UserService;

@Controller
@RequestMapping("/team")
public class TeamController {

    @Autowired
    private UserService userService;

    @Autowired
    private PokemonTeamRepository pokemonTeamRepository;

    @PostMapping("/add")
    public String addPokemonToTeam(
            @RequestParam Integer pokemonId,
            Authentication auth) {

        System.out.println("Pokemon recebido: " + pokemonId);

        String email = auth.getName();
        User user = userService.buscarPorEmail(email);

        PokemonTeam pokemonTeam = new PokemonTeam();
        pokemonTeam.setTeamId(user.getId());
        pokemonTeam.setPokemonId(pokemonId);

        List<PokemonTeam> existingTeams =
                pokemonTeamRepository.findByTeamId(user.getId());

        if (existingTeams.size() >= 6) {
            return "redirect:/profile?error=team_full";
        }

        pokemonTeamRepository.save(pokemonTeam);

        System.out.println("Salvo com sucesso!");

        return "redirect:/pokemon/" + pokemonId;
    }

    @PostMapping("/remove")
    public String removePokemonFromTeam(
            @RequestParam Integer pokemonId,
            Authentication auth) { 
        String email = auth.getName();
            User user = userService.buscarPorEmail(email);

            pokemonTeamRepository.deleteByTeamIdAndPokemonId(user.getId(), pokemonId);
            System.out.println("Removido com sucesso!");
            return "redirect:/profile";
    }
}
