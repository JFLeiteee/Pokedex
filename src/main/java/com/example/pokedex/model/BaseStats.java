/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example.pokedex.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 *
 * @author Pichau
 */
public class BaseStats {
    private int HP;
    private int Attack;
    private int Defense;

    @JsonProperty("Sp. Attack")
    private int spAttack;

    @JsonProperty("Sp. Defense")
    private int spDefense;

    private int Speed;

    public BaseStats(){}

    public int getHP() {
        return HP;
    }

    public int getAttack() {
        return Attack;
    }

    public int getDefense() {
        return Defense;
    }

    public int getSpAttack() {
        return spAttack;
    }

    public int getSpDefense() {
        return spDefense;
    }

    public int getSpeed() {
        return Speed;
    }
}
