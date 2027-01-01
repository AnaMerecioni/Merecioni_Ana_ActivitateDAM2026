package com.example.activitate_suplimentara_mini_proiect;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ActivitateDetalii extends ActivitateBaza {
    public static final String ID_CALATORIE = "idCalatorie";

    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler handler = new Handler(Looper.getMainLooper());
    private Calatorie calatorie;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        pregatesteEcran(R.layout.activity_detalii, true);

        int id = getIntent().getIntExtra(ID_CALATORIE, 0);
        calatorie = CalatoriiDB.getInstance(this).calatorieDao().selecteaza(id);
        if (calatorie == null) {
            finish();
            return;
        }
        setTitle(calatorie.getDestinatie());

        TextView tvCalatorie = findViewById(R.id.calatorie_TV);
        String stare = getString(calatorie.isConfirmata() ? R.string.confirmata : R.string.neconfirmata);
        tvCalatorie.setText(getString(R.string.perioada,
                calatorie.getDataPlecare(), calatorie.getDataIntoarcere())
                + "\n" + getString(R.string.cazare_stare, calatorie.getCazare(), stare));
        incarcaVremea();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (calatorie != null) {
            afiseazaZborul();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdownNow();
        handler.removeCallbacksAndMessages(null);
    }

    private void afiseazaZborul() {
        Zbor zbor = CalatoriiDB.getInstance(this).zborDao().selecteaza(calatorie.getId());
        TextView tvZbor = findViewById(R.id.zbor_TV);
        Button btnZbor = findViewById(R.id.zbor_BTN);

        if (zbor == null) {
            tvZbor.setText(R.string.fara_zbor);
            btnZbor.setText(R.string.cauta_zbor);
        } else {
            tvZbor.setText(getString(R.string.companie_zbor, zbor.getCompanie(), zbor.getNumarZbor())
                    + "\n" + ZborAdapter.descriere(this, zbor));
            btnZbor.setText(R.string.schimba_zborul);
        }
    }

    private void incarcaVremea() {
        Oras oras = Oras.DESTINATII.get(Oras.pozitie(Oras.DESTINATII, calatorie.getCodAeroport()));
        String link = String.format(Locale.US, "https://api.open-meteo.com/v1/forecast"
                        + "?latitude=%.2f&longitude=%.2f&current=temperature_2m"
                        + "&daily=temperature_2m_min,temperature_2m_max&timezone=auto&forecast_days=1",
                oras.getLatitudine(), oras.getLongitudine());
        executor.execute(() -> {
            String mesaj;
            try {
                JSONObject raspuns = new JSONObject(Internet.descarca(link));
                JSONObject zi = raspuns.getJSONObject("daily");
                mesaj = getString(R.string.vremea,
                        raspuns.getJSONObject("current").getDouble("temperature_2m"),
                        zi.getJSONArray("temperature_2m_min").getDouble(0),
                        zi.getJSONArray("temperature_2m_max").getDouble(0));
            } catch (IOException | JSONException e) {
                mesaj = getString(R.string.eroare_vreme);
            }
            String rezultat = mesaj;
            handler.post(() -> {
                TextView tvVreme = findViewById(R.id.vreme_TV);
                tvVreme.setText(rezultat);
            });
        });
    }

    public void deschideZboruri(View view) {
        Intent it = new Intent(this, ActivitateZboruri.class);
        it.putExtra(ID_CALATORIE, calatorie.getId());
        startActivity(it);
    }

    public void deschideOras(View view) {
        Intent it = new Intent(this, ActivitateWeb.class);
        it.putExtra(ActivitateWeb.ORAS, calatorie.getDestinatie());
        startActivity(it);
    }
}
