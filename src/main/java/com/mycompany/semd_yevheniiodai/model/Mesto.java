package com.mycompany.semd_yevheniiodai.model;
public record Mesto(String nazev, int pocetObyvatel) {
    public Mesto {
        if(nazev==null || nazev.isBlank() || nazev.contains(";") || nazev.contains("\n") || nazev.contains("\r")) throw new IllegalArgumentException("Neplatný název města");
        if(pocetObyvatel<0) throw new IllegalArgumentException("Neplatný počet obyvatel");
    }
    public String toString() { return nazev+" ("+pocetObyvatel+" obyvatel)"; }
}
