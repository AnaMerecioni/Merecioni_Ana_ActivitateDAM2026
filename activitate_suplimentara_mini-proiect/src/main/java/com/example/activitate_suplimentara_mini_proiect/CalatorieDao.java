package com.example.activitate_suplimentara_mini_proiect;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface CalatorieDao {
    @Insert
    void insereaza(Calatorie calatorie);

    @Query("SELECT * FROM calatorii ORDER BY dataPlecare")
    List<Calatorie> selecteazaDupaData();

    @Query("SELECT * FROM calatorii ORDER BY buget")
    List<Calatorie> selecteazaDupaBuget();

    @Query("SELECT * FROM calatorii WHERE id = :id")
    Calatorie selecteaza(int id);

    @Delete
    void sterge(Calatorie calatorie);
}
