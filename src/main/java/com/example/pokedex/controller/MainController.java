package com.example.pokedex.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.pokedex.model.Pokemon;
import com.example.pokedex.model.PokemonTeam;
import com.example.pokedex.model.PokemonTeamRepository;
import com.example.pokedex.model.User;
import com.example.pokedex.model.UserService;
import com.example.pokedex.service.PokemonService;
 
@Controller
public class MainController {
 
    @Autowired
    PokemonService pokemonService;
    
    @Autowired
    UserService userService;

    @Autowired
    private PokemonTeamRepository pokemonTeamRepository;
 
    @GetMapping("/")
    public String index(Authentication auth, Model model){
        List<Integer> teamPokemonIds = List.of();

        if (auth != null) {
            String email = auth.getName();

            User user = userService.buscarPorEmail(email);

            teamPokemonIds = pokemonTeamRepository
                .findByTeamId(user.getId())
                .stream()
                .map(PokemonTeam::getPokemonId)
                .toList();
        }

    model.addAttribute("teamPokemonIds", teamPokemonIds);

    return "index";
    }

    @GetMapping("/pokemon/{id}")
    public String pokemon(@PathVariable int id, Model model) {
        Pokemon pokemon = pokemonService.buscarPorId(id);

        model.addAttribute("pokemon", pokemon);
        model.addAttribute("previousPokemon", pokemonService.buscarAnterior(id));
        model.addAttribute("nextPokemon", pokemonService.buscarProximo(id));


        return "pokemon";
    }

    @GetMapping("/profile")
    public String profile(Authentication auth, Model model) {

        String email = auth.getName();

        User user = userService.buscarPorEmail(email);

        List<PokemonTeam> teamEntries =
            pokemonTeamRepository.findByTeamId(user.getId());

            List<Pokemon> team = teamEntries.stream()
            .map(entry -> pokemonService.buscarPorId(entry.getPokemonId()))
            .toList();

        model.addAttribute(
            "user",
            user
        );

        model.addAttribute(
            "team",
            team
        );

        return "profile";
    }
    
    @GetMapping("/signup")
    public String signup(Model model){
        model.addAttribute("user", new User());
        return "signup-page";
    }

    @PostMapping("/signup")
    public String signupPost(@ModelAttribute User user) {

        userService.inserirUsuario(user);

        return "redirect:/profile";
    }
    
    @GetMapping("/login")
    public String login(){
        return "login";
    }

    @PostMapping("/profile/update")
    public String updateProfile(@ModelAttribute User user, Authentication auth) {
        String email = auth.getName();
        User existingUser = userService.buscarPorEmail(email);
        existingUser.setUsername(user.getUsername());
        userService.atualizarUsuario(existingUser);
        return "redirect:/profile";
    }

    @PostMapping("/profile/email/update")
    public String updateEmail(@ModelAttribute User user, Authentication auth) {
        String email = auth.getName();
        User existingUser = userService.buscarPorEmail(email);
        existingUser.setEmail(user.getEmail());
        userService.atualizarEmail(existingUser);
        return "redirect:/logout";
    }
}
