package com.example.activitate_suplimentara_mini_proiect;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;

@Dao
public interface ZborDao {
    @Insert
    void insereaza(Zbor zbor);

    @Query("SELECT * FROM zboruri WHERE calatorieId = :calatorieId")
    Zbor selecteaza(int calatorieId);

    @Query("DELETE FROM zboruri WHERE calatorieId = :calatorieId")
    void sterge(int calatorieId);

    @Transaction
    default void inlocuieste(Zbor zbor) {
        sterge(zbor.getCalatorieId());
        insereaza(zbor);
    }
}
