/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example.pokedex.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    UserDAO udao;

    @Autowired
    PasswordEncoder encoder;

    public void inserirUsuario(User user) {
        user.setPassword(encoder.encode(user.getPassword()));
        udao.inserirUsuario(user);
    }

    public User buscarPorEmail(String email) {
        return udao.buscarPorEmail(email);
    }

    public void atualizarUsuario(User user) {
        udao.atualizarUsuario(user);
    }

    public void atualizarEmail(User user) {
        udao.atualizarEmail(user);
    }

    
}
