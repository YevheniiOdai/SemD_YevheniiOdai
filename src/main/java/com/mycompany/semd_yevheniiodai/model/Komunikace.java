package com.mycompany.semd_yevheniiodai.model;
public record Komunikace(int cislo, String trida) {
    public Komunikace {
        if(cislo<=0 || trida==null || trida.isBlank() || trida.contains(";") || trida.contains("\n") || trida.contains("\r")) throw new IllegalArgumentException("Neplatná komunikace");
    }
    public String toString() { return cislo+" ("+trida+")"; }
}
