package com.example.activitate_suplimentara_mini_proiect;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "calatorii")
public class Calatorie {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String destinatie;
    private String codAeroport;
    private String dataPlecare;
    private String dataIntoarcere;
    private double buget;
    private String cazare;
    private boolean confirmata;

    public Calatorie(String destinatie, String codAeroport, String dataPlecare,
                     String dataIntoarcere, double buget, String cazare, boolean confirmata) {
        this.destinatie = destinatie;
        this.codAeroport = codAeroport;
        this.dataPlecare = dataPlecare;
        this.dataIntoarcere = dataIntoarcere;
        this.buget = buget;
        this.cazare = cazare;
        this.confirmata = confirmata;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDestinatie() {
        return destinatie;
    }

    public void setDestinatie(String destinatie) {
        this.destinatie = destinatie;
    }

    public String getCodAeroport() {
        return codAeroport;
    }

    public void setCodAeroport(String codAeroport) {
        this.codAeroport = codAeroport;
    }

    public String getDataPlecare() {
        return dataPlecare;
    }

    public void setDataPlecare(String dataPlecare) {
        this.dataPlecare = dataPlecare;
    }

    public String getDataIntoarcere() {
        return dataIntoarcere;
    }

    public void setDataIntoarcere(String dataIntoarcere) {
        this.dataIntoarcere = dataIntoarcere;
    }

    public double getBuget() {
        return buget;
    }

    public void setBuget(double buget) {
        this.buget = buget;
    }

    public String getCazare() {
        return cazare;
    }

    public void setCazare(String cazare) {
        this.cazare = cazare;
    }

    public boolean isConfirmata() {
        return confirmata;
    }

    public void setConfirmata(boolean confirmata) {
        this.confirmata = confirmata;
    }

    @Override
    public String toString() {
        return destinatie + " (" + dataPlecare + " - " + dataIntoarcere + "), buget " + buget + " EUR";
    }
}
