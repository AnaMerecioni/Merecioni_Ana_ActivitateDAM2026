package com.example.seminar4;

import android.os.Parcel;
import android.os.Parcelable;
import android.widget.BaseAdapter;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.io.Serializable;
@Entity(tableName = "masini")
public class Masina  implements Parcelable {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String numeModel;
    private String marca;
    private boolean esteNoua;
    private String tipCombustibil;
    private float notaDeLaUtilizator;
    private boolean areAerConditionat;

    public Masina(String numeModel, String marca, boolean esteNoua,
                  String tipCombustibil, float notaDeLaUtilizator,
                  boolean areAerConditionat) {
        this.numeModel = numeModel;
        this.marca = marca;
        this.esteNoua = esteNoua;
        this.tipCombustibil = tipCombustibil;
        this.notaDeLaUtilizator = notaDeLaUtilizator;
        this.areAerConditionat = areAerConditionat;
    }
    /*public Masina(String numeModel, String marca, boolean esteNoua,
                  String tipCombustibil, float notaDeLaUtilizator,
                  boolean areAerConditionat,int id) {
        this.numeModel = numeModel;
        this.marca = marca;
        this.esteNoua = esteNoua;
        this.tipCombustibil = tipCombustibil;
        this.notaDeLaUtilizator = notaDeLaUtilizator;
        this.areAerConditionat = areAerConditionat;
        this.id=id;
    }*/
    @Ignore
    protected Masina(Parcel in) {
        id=in.readInt();
        numeModel = in.readString();
        marca = in.readString();
        esteNoua = in.readByte() != 0;
        tipCombustibil = in.readString();
        notaDeLaUtilizator = in.readFloat();
        areAerConditionat = in.readByte() != 0;
    }


    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(id);
        dest.writeString(numeModel);
        dest.writeString(marca);
        dest.writeByte((byte) (esteNoua ? 1 : 0));
        dest.writeString(tipCombustibil);
        dest.writeFloat(notaDeLaUtilizator);
        dest.writeByte((byte) (areAerConditionat ? 1 : 0));
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Masina> CREATOR = new Creator<Masina>() {
        @Override
        public Masina createFromParcel(Parcel in) {
            return new Masina(in);
        }

        @Override
        public Masina[] newArray(int size) {
            return new Masina[size];
        }
    };
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getNumeModel() {
        return numeModel;
    }

    public void setNumeModel(String numeModel) {
        this.numeModel = numeModel;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public boolean isEsteNoua() {
        return esteNoua;
    }

    public void setEsteNoua(boolean esteNoua) {
        this.esteNoua = esteNoua;
    }

    public String getTipCombustibil() {
        return tipCombustibil;
    }

    public void setTipCombustibil(String tipCombustibil) {
        this.tipCombustibil = tipCombustibil;
    }

    public float getNotaDeLaUtilizator() {
        return notaDeLaUtilizator;
    }

    public void setNotaDeLaUtilizator(float notaDeLaUtilizator) {
        this.notaDeLaUtilizator = notaDeLaUtilizator;
    }

    public boolean isAreAerConditionat() {
        return areAerConditionat;
    }

    public void setAreAerConditionat(boolean areAerConditionat) {
        this.areAerConditionat = areAerConditionat;
    }

    @Override
    public String toString() {
        String stare = "second-hand";
        if (esteNoua) {
            stare = "noua";
        }
        String aer = "fara aer conditionat";
        if (areAerConditionat) {
            aer = "cu aer conditionat";
        }
        return marca + " " + numeModel + " (" + stare + ", " + tipCombustibil
                + ", " + aer + ", nota " + notaDeLaUtilizator + ")";
    }
}
