package com.example.activitate_suplimentara_mini_proiect;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(tableName = "zboruri",
        foreignKeys = @ForeignKey(entity = Calatorie.class, parentColumns = "id",
                childColumns = "calatorieId", onDelete = ForeignKey.CASCADE),
        indices = @Index(value = "calatorieId", unique = true))
public class Zbor {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private int calatorieId;
    private String companie;
    private String numarZbor;
    private String plecare;
    private String sosire;
    private String oraPlecare;
    private String oraSosire;
    private int durata;
    private int escale;
    private double pret;

    public Zbor(String companie, String numarZbor, String plecare, String sosire,
                String oraPlecare, String oraSosire, int durata, int escale, double pret) {
        this.companie = companie;
        this.numarZbor = numarZbor;
        this.plecare = plecare;
        this.sosire = sosire;
        this.oraPlecare = oraPlecare;
        this.oraSosire = oraSosire;
        this.durata = durata;
        this.escale = escale;
        this.pret = pret;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCalatorieId() {
        return calatorieId;
    }

    public void setCalatorieId(int calatorieId) {
        this.calatorieId = calatorieId;
    }

    public String getCompanie() {
        return companie;
    }

    public String getNumarZbor() {
        return numarZbor;
    }

    public String getPlecare() {
        return plecare;
    }

    public String getSosire() {
        return sosire;
    }

    public String getOraPlecare() {
        return oraPlecare;
    }

    public String getOraSosire() {
        return oraSosire;
    }

    public int getDurata() {
        return durata;
    }

    public int getEscale() {
        return escale;
    }

    public double getPret() {
        return pret;
    }

    @Override
    public String toString() {
        return companie + " " + numarZbor + ", " + plecare + " - " + sosire + ", " + pret + " EUR";
    }
}
