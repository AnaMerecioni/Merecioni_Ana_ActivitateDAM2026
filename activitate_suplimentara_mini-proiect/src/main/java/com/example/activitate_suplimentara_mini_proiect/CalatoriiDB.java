package com.example.activitate_suplimentara_mini_proiect;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Calatorie.class, Zbor.class}, version = 1, exportSchema = false)
public abstract class CalatoriiDB extends RoomDatabase {
    private static CalatoriiDB instanta;

    public abstract CalatorieDao calatorieDao();

    public abstract ZborDao zborDao();

    public static CalatoriiDB getInstance(Context context) {
        if (instanta == null) {
            instanta = Room.databaseBuilder(context.getApplicationContext(), CalatoriiDB.class, "calatorii.db")
                    .allowMainThreadQueries()
                    .build();
        }
        return instanta;
    }
}
