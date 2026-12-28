package com.example.activitate_suplimentara_mini_proiect;

import android.content.Context;
import android.content.SharedPreferences;

public class Setari {
    private static final String FISIER = "setari";

    public static String getPlecare(Context context) {
        return preferinte(context).getString("plecare", "OTP");
    }

    public static boolean isDupaBuget(Context context) {
        return preferinte(context).getBoolean("dupaBuget", false);
    }

    public static void salveaza(Context context, String plecare, boolean dupaBuget) {
        SharedPreferences.Editor editor = preferinte(context).edit();
        editor.putString("plecare", plecare);
        editor.putBoolean("dupaBuget", dupaBuget);
        editor.apply();
    }

    private static SharedPreferences preferinte(Context context) {
        return context.getSharedPreferences(FISIER, Context.MODE_PRIVATE);
    }
}
