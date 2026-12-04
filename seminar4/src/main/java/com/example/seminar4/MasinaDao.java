package com.example.seminar4;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
    public interface MasinaDao {
        @Insert
        long insereaza(Masina masina);
        @Query("SELECT * FROM masini")
        List<Masina> selecteazaToate();
        @Query("SELECT * FROM masini WHERE marca = :marca") List<Masina> selecteazaDupaMarca(String marca);
        @Query("SELECT COUNT(*) FROM masini") int numara();
        @Update
        void modifica(Masina masina);
        @Delete
        void sterge(Masina masina);
    }