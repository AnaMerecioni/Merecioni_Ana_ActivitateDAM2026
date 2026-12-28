package com.example.activitate_suplimentara_mini_proiect;

import android.os.Bundle;
import android.widget.TextView;

public class ActivitateDetalii extends ActivitateBaza {
    public static final String ID_CALATORIE = "idCalatorie";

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
    }
}
