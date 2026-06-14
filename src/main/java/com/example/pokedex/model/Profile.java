/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example.pokedex.model;

import java.util.List;

/**
 *
 * @author Pichau
 */
public class Profile {
    private String height;
    private String weight;
    private List<String> egg;
    private List<List<String>> ability;
    private String gender;

    public Profile(){}

    public String getHeight() {
        return height;
    }

    public String getWeight() {
        return weight;
    }

    public List<String> getEgg() {
        return egg;
    }

    public List<List<String>> getAbility() {
        return ability;
    }

    public String getGender() {
        return gender;
    }
}
