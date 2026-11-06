package com.example.aprofundare_lab4;
import android.os.Parcel;
import android.os.Parcelable;

import java.io.Serializable;
public class Apartament implements Serializable, Parcelable {
    private String adresa;
    private String oras;
    private boolean areBalcon;
    private String nrCamere;
    private float nota;
    private boolean esteMobilat;


    protected Apartament(Parcel in) {
        adresa = in.readString();
        oras = in.readString();
        areBalcon = in.readByte() != 0;
        nrCamere = in.readString();
        nota = in.readFloat();
        esteMobilat = in.readByte() != 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(adresa);
        dest.writeString(oras);
        dest.writeByte((byte) (areBalcon ? 1 : 0));
        dest.writeString(nrCamere);
        dest.writeFloat(nota);
        dest.writeByte((byte) (esteMobilat ? 1 : 0));
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Apartament> CREATOR = new Creator<Apartament>() {
        @Override
        public Apartament createFromParcel(Parcel in) {
            return new Apartament(in);
        }

        @Override
        public Apartament[] newArray(int size) {
            return new Apartament[size];
        }
    };

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public String getOras() {
        return oras;
    }

    public void setOras(String oras) {
        this.oras = oras;
    }

    public boolean isAreBalcon() {
        return areBalcon;
    }

    public void setAreBalcon(boolean areBalcon) {
        this.areBalcon = areBalcon;
    }

    public String getNrCamere() {
        return nrCamere;
    }

    public void setNrCamere(String nrCamere) {
        this.nrCamere = nrCamere;
    }

    public float getNota() {
        return nota;
    }

    public void setNota(float nota) {
        this.nota = nota;
    }

    public boolean isEsteMobilat() {
        return esteMobilat;
    }

    public void setEsteMobilat(boolean esteMobilat) {
        this.esteMobilat = esteMobilat;
    }

    public Apartament(String adresa, String oras, boolean areBalcon, String nrCamere, float nota, boolean esteMobilat) {
        this.adresa = adresa;
        this.oras = oras;
        this.areBalcon = areBalcon;
        this.nrCamere = nrCamere;
        this.nota = nota;
        this.esteMobilat = esteMobilat;
    }

    @Override
    public String toString() {
        return "Apartament{" +
                "adresa='" + adresa + '\'' +
                ", oras='" + oras + '\'' +
                ", areBalcon=" + areBalcon +
                ", nrCamere='" + nrCamere + '\'' +
                ", nota=" + nota +
                ", esteMobilat=" + esteMobilat +
                '}';
    }
}
