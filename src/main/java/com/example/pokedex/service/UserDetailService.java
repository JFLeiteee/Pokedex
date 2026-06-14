package com.example.pokedex.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.pokedex.model.User;
import com.example.pokedex.model.UserRepository;

@Service
public class UserDetailService
implements UserDetailsService {

    @Autowired
    UserRepository repository;

    @Override
    public UserDetails
    loadUserByUsername(
        String email
    ) throws UsernameNotFoundException {

        System.out.println(
        "Tentando login com: "
        + email
    );


        User user = repository.findByEmail(email).orElseThrow(() -> 
                    new UsernameNotFoundException(
                    "Usuário não encontrado"
                )
            );

        return
            org.springframework.security.core.userdetails.User

            .builder()

            .username(
                user.getEmail()
            )

            .password(
                user.getPassword()
            )

            .roles("USER")

            .build();

    }

}