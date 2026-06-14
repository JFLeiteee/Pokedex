/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

package com.example.pokedex.model;

import java.util.Optional;

import org.springframework.data.repository.CrudRepository;

/**
 *
 * @author Pichau
 */
public interface UserRepository extends CrudRepository<User, Integer>{

    Optional<User> findByEmail(
        String email
    );
}
