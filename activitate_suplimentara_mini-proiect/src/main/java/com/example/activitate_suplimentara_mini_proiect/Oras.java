package com.example.activitate_suplimentara_mini_proiect;

import java.util.Arrays;
import java.util.List;

public class Oras {
    private final String nume;
    private final String codAeroport;

    public Oras(String nume, String codAeroport) {
        this.nume = nume;
        this.codAeroport = codAeroport;
    }

    public static final List<Oras> DESTINATII = Arrays.asList(
            new Oras("Roma", "FCO"),
            new Oras("Paris", "CDG"),
            new Oras("Londra", "LTN"),
            new Oras("Barcelona", "BCN"),
            new Oras("Madrid", "MAD"),
            new Oras("Atena", "ATH"),
            new Oras("Viena", "VIE"),
            new Oras("Amsterdam", "AMS"),
            new Oras("Istanbul", "IST"),
            new Oras("Lisabona", "LIS"),
            new Oras("Berlin", "BER"));

    public String getNume() {
        return nume;
    }

    public String getCodAeroport() {
        return codAeroport;
    }

    @Override
    public String toString() {
        return nume + " (" + codAeroport + ")";
    }
}
