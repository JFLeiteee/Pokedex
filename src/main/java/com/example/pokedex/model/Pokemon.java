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
public class Pokemon {
    private int id;
    private Name name;
    private List<String> type;
    private BaseStats base;
    private String species;
    private String description;
    private Evolution evolution;
    private Profile profile;
    private Image image;

    public Pokemon(){}

    public int getId() {
        return id;
    }

    public Name getName() {
        return name;
    }

    public List<String> getType() {
        return type;
    }

    public BaseStats getBase() {
        return base;
    }

    public String getSpecies() {
        return species;
    }

    public String getDescription() {
        return description;
    }

    public Evolution getEvolution() {
        return evolution;
    }

    public Profile getProfile() {
        return profile;
    }

    public Image getImage() {
        return image;
    }
}