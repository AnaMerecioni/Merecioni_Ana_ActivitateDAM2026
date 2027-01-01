package com.example.activitate_suplimentara_mini_proiect;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;

import org.json.JSONException;

import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ActivitateZboruri extends ActivitateBaza {
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final List<Zbor> toateZborurile = new ArrayList<>();
    private final List<Zbor> zboruriAfisate = new ArrayList<>();
    private ZborAdapter adapter;
    private Calatorie calatorie;
    private boolean dinFisier;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        pregatesteEcran(R.layout.activity_zboruri, true);

        int id = getIntent().getIntExtra(ActivitateDetalii.ID_CALATORIE, 0);
        calatorie = CalatoriiDB.getInstance(this).calatorieDao().selecteaza(id);
        if (calatorie == null) {
            finish();
            return;
        }
        afiseazaMesaj(getString(R.string.zboruri_spre,
                calatorie.getDestinatie(), calatorie.getDataPlecare()));

        Spinner spPlecare = findViewById(R.id.plecare_SP);
        ArrayAdapter<Oras> adapterOrase = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, Oras.PLECARI);
        adapterOrase.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spPlecare.setAdapter(adapterOrase);
        spPlecare.setSelection(Oras.pozitie(Oras.PLECARI, Setari.getPlecare(this)));

        CheckBox cbDirecte = findViewById(R.id.directe_CB);
        cbDirecte.setOnCheckedChangeListener((buton, bifat) -> {
            if (!toateZborurile.isEmpty()) {
                filtreaza();
            }
        });

        adapter = new ZborAdapter(this, zboruriAfisate);
        ListView lv = findViewById(R.id.zboruri_LV);
        lv.setAdapter(adapter);
        lv.setOnItemClickListener((parent, view, position, idRand) ->
                confirmaAlegerea(zboruriAfisate.get(position)));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdownNow();
        handler.removeCallbacksAndMessages(null);
    }

    public void cautaZboruri(View view) {
        Spinner spPlecare = findViewById(R.id.plecare_SP);
        Button btnCauta = findViewById(R.id.cauta_BTN);
        String plecare = ((Oras) spPlecare.getSelectedItem()).getCodAeroport();
        btnCauta.setEnabled(false);
        toateZborurile.clear();
        zboruriAfisate.clear();
        adapter.notifyDataSetChanged();
        afiseazaMesaj(getString(R.string.se_cauta));

        executor.execute(() -> {
            List<Zbor> rezultat = null;
            boolean salvat = false;
            String fisier = "zboruri_" + plecare + "_" + calatorie.getCodAeroport()
                    + "_" + calatorie.getDataPlecare() + ".json";
            try {
                String text = Internet.descarca(construiesteLink(plecare));
                rezultat = ZborParser.parseaza(text);
                if (!rezultat.isEmpty()) {
                    salveazaInFisier(fisier, text);
                }
            } catch (IOException | JSONException e) {
                try {
                    rezultat = ZborParser.parseaza(Internet.citeste(openFileInput(fisier)));
                    salvat = true;
                } catch (IOException | JSONException lipsa) {
                    rezultat = null;
                }
            }
            List<Zbor> zboruri = rezultat;
            boolean esteSalvat = salvat;
            handler.post(() -> {
                if (isDestroyed()) {
                    return;
                }
                btnCauta.setEnabled(true);
                if (zboruri == null) {
                    afiseazaMesaj(getString(R.string.eroare_zboruri));
                    return;
                }
                dinFisier = esteSalvat;
                toateZborurile.addAll(zboruri);
                filtreaza();
            });
        });
    }

    private String construiesteLink(String plecare) {
        return Uri.parse("https://serpapi.com/search").buildUpon()
                .appendQueryParameter("engine", "google_flights")
                .appendQueryParameter("departure_id", plecare)
                .appendQueryParameter("arrival_id", calatorie.getCodAeroport())
                .appendQueryParameter("outbound_date", calatorie.getDataPlecare())
                .appendQueryParameter("type", "2")
                .appendQueryParameter("currency", "EUR")
                .appendQueryParameter("api_key", BuildConfig.SERPAPI_KEY)
                .build().toString();
    }

    private void salveazaInFisier(String fisier, String text) {
        try (FileOutputStream fos = openFileOutput(fisier, MODE_PRIVATE)) {
            fos.write(text.getBytes(StandardCharsets.UTF_8));
        } catch (IOException e) {
            deleteFile(fisier);
        }
    }

    private void filtreaza() {
        CheckBox cbDirecte = findViewById(R.id.directe_CB);
        zboruriAfisate.clear();
        for (Zbor zbor : toateZborurile) {
            if (!cbDirecte.isChecked() || zbor.getEscale() == 0) {
                zboruriAfisate.add(zbor);
            }
        }
        adapter.notifyDataSetChanged();
        if (zboruriAfisate.isEmpty()) {
            afiseazaMesaj(getString(R.string.niciun_zbor));
        } else {
            afiseazaMesaj(getString(dinFisier ? R.string.zboruri_salvate : R.string.zboruri_gasite,
                    zboruriAfisate.size()));
        }
    }

    private void confirmaAlegerea(Zbor zbor) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.alegi_zborul)
                .setMessage(getString(R.string.companie_zbor, zbor.getCompanie(), zbor.getNumarZbor())
                        + "\n" + ZborAdapter.descriere(this, zbor)
                        + "\n" + getString(R.string.suma, zbor.getPret()))
                .setPositiveButton(R.string.alege, (dialog, which) -> {
                    zbor.setCalatorieId(calatorie.getId());
                    CalatoriiDB.getInstance(this).zborDao().inlocuieste(zbor);
                    finish();
                })
                .setNegativeButton(R.string.renunta, null)
                .show();
    }

    private void afiseazaMesaj(String mesaj) {
        TextView tvMesaj = findViewById(R.id.mesaj_TV);
        tvMesaj.setText(mesaj);
    }
}
