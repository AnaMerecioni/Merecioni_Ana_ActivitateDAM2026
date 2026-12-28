package com.example.activitate_suplimentara_mini_proiect;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.RadioGroup;
import android.widget.Spinner;

public class ActivitateSetari extends ActivitateBaza {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        pregatesteEcran(R.layout.activity_setari, true);

        Spinner spPlecare = findViewById(R.id.plecare_SP);
        ArrayAdapter<Oras> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, Oras.PLECARI);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spPlecare.setAdapter(adapter);
        spPlecare.setSelection(Oras.pozitie(Oras.PLECARI, Setari.getPlecare(this)));

        RadioGroup rgOrdonare = findViewById(R.id.ordonare_RG);
        rgOrdonare.check(Setari.isDupaBuget(this) ? R.id.buget_RB : R.id.data_RB);
    }

    public void salveazaSetari(View view) {
        Spinner spPlecare = findViewById(R.id.plecare_SP);
        RadioGroup rgOrdonare = findViewById(R.id.ordonare_RG);
        Oras oras = (Oras) spPlecare.getSelectedItem();
        Setari.salveaza(this, oras.getCodAeroport(),
                rgOrdonare.getCheckedRadioButtonId() == R.id.buget_RB);
        finish();
    }
}
