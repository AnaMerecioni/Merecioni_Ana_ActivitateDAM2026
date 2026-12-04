package com.example.seminar4;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

    @Database(entities = {Masina.class}, version = 1, exportSchema = false)
    public abstract class MasiniDB extends RoomDatabase {
        private static MasiniDB instanta;
        public abstract MasinaDao masinaDao();

        public static MasiniDB getInstance(Context context) {
            if (instanta ==null) {
                instanta = Room.databaseBuilder(context, MasiniDB.class, "masini.db").allowMainThreadQueries().build();
            }
            return instanta;
        }
    }

