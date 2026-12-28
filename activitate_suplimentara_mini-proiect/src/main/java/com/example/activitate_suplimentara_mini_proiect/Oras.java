package com.example.activitate_suplimentara_mini_proiect;

import java.util.Arrays;
import java.util.List;

public class Oras {
    private final String nume;
    private final String codAeroport;
    private final double latitudine;
    private final double longitudine;

    public Oras(String nume, String codAeroport, double latitudine, double longitudine) {
        this.nume = nume;
        this.codAeroport = codAeroport;
        this.latitudine = latitudine;
        this.longitudine = longitudine;
    }

    public static final List<Oras> PLECARI = Arrays.asList(
            new Oras("București", "OTP", 44.43, 26.10),
            new Oras("Cluj-Napoca", "CLJ", 46.77, 23.60),
            new Oras("Timișoara", "TSR", 45.75, 21.23),
            new Oras("Iași", "IAS", 47.16, 27.59),
            new Oras("Sibiu", "SBZ", 45.80, 24.15));

    public static final List<Oras> DESTINATII = Arrays.asList(
            new Oras("Roma", "FCO", 41.89, 12.51),
            new Oras("Paris", "CDG", 48.85, 2.35),
            new Oras("Londra", "LTN", 51.51, -0.13),
            new Oras("Barcelona", "BCN", 41.39, 2.16),
            new Oras("Madrid", "MAD", 40.42, -3.70),
            new Oras("Atena", "ATH", 37.98, 23.73),
            new Oras("Viena", "VIE", 48.21, 16.37),
            new Oras("Amsterdam", "AMS", 52.37, 4.89),
            new Oras("Istanbul", "IST", 41.01, 28.95),
            new Oras("Lisabona", "LIS", 38.72, -9.13),
            new Oras("Berlin", "BER", 52.52, 13.41));

    public static int pozitie(List<Oras> orase, String codAeroport) {
        for (int i = 0; i < orase.size(); i++) {
            if (orase.get(i).codAeroport.equals(codAeroport)) {
                return i;
            }
        }
        return 0;
    }

    public String getNume() {
        return nume;
    }

    public String getCodAeroport() {
        return codAeroport;
    }

    public double getLatitudine() {
        return latitudine;
    }

    public double getLongitudine() {
        return longitudine;
    }

    @Override
    public String toString() {
        return nume + " (" + codAeroport + ")";
    }
}
