package com.example.activitate_suplimentara_mini_proiect;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ZborParser {

    public static List<Zbor> parseaza(String text) throws JSONException {
        JSONObject radacina = new JSONObject(text);
        List<Zbor> lista = new ArrayList<>();
        adauga(radacina.optJSONArray("best_flights"), lista);
        adauga(radacina.optJSONArray("other_flights"), lista);
        Collections.sort(lista, Comparator.comparingDouble(Zbor::getPret));
        return lista;
    }

    private static void adauga(JSONArray oferte, List<Zbor> lista) throws JSONException {
        if (oferte == null) {
            return;
        }
        for (int i = 0; i < oferte.length(); i++) {
            JSONObject oferta = oferte.getJSONObject(i);
            JSONArray segmente = oferta.optJSONArray("flights");
            if (!oferta.has("price") || segmente == null || segmente.length() == 0) {
                continue;
            }
            JSONObject primul = segmente.getJSONObject(0);
            JSONObject ultimul = segmente.getJSONObject(segmente.length() - 1);
            JSONObject plecare = primul.getJSONObject("departure_airport");
            JSONObject sosire = ultimul.getJSONObject("arrival_airport");
            lista.add(new Zbor(
                    primul.optString("airline"),
                    primul.optString("flight_number"),
                    plecare.getString("id"),
                    sosire.getString("id"),
                    plecare.getString("time"),
                    sosire.getString("time"),
                    oferta.optInt("total_duration"),
                    segmente.length() - 1,
                    oferta.getDouble("price")));
        }
    }
}
