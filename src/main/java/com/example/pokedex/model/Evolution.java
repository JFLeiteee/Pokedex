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
public class Evolution {
     private List<List<String>> next;

    public Evolution(){}

    public List<List<String>> getNext() {
        return next;
    }

    public void setNext(List<List<String>> next) {
        this.next = next;
    }
}
