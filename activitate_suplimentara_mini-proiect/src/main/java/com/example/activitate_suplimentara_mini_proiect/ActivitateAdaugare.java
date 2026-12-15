package com.example.activitate_suplimentara_mini_proiect;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import java.util.Calendar;
import java.util.Locale;

public class ActivitateAdaugare extends ActivitateBaza {
    private String dataPlecare;
    private String dataIntoarcere;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        pregatesteEcran(R.layout.activity_adaugare, true);

        Spinner spDestinatie = findViewById(R.id.destinatie_SP);
        ArrayAdapter<Oras> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, Oras.DESTINATII);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spDestinatie.setAdapter(adapter);

        if (savedInstanceState != null) {
            dataPlecare = savedInstanceState.getString("dataPlecare");
            dataIntoarcere = savedInstanceState.getString("dataIntoarcere");
            afiseazaDatele();
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("dataPlecare", dataPlecare);
        outState.putString("dataIntoarcere", dataIntoarcere);
    }

    public void alegePlecarea(View view) {
        alegeData(true);
    }

    public void alegeIntoarcerea(View view) {
        alegeData(false);
    }

    private void alegeData(boolean estePlecare) {
        Calendar azi = Calendar.getInstance();
        DatePickerDialog dialog = new DatePickerDialog(this, (picker, an, luna, zi) -> {
            String data = String.format(Locale.US, "%04d-%02d-%02d", an, luna + 1, zi);
            if (estePlecare) {
                dataPlecare = data;
            } else {
                dataIntoarcere = data;
            }
            afiseazaDatele();
        }, azi.get(Calendar.YEAR), azi.get(Calendar.MONTH), azi.get(Calendar.DAY_OF_MONTH));
        dialog.getDatePicker().setMinDate(azi.getTimeInMillis());
        dialog.show();
    }

    private void afiseazaDatele() {
        Button btnPlecare = findViewById(R.id.plecare_BTN);
        Button btnIntoarcere = findViewById(R.id.intoarcere_BTN);
        if (dataPlecare != null) {
            btnPlecare.setText(getString(R.string.data_plecare, dataPlecare));
        }
        if (dataIntoarcere != null) {
            btnIntoarcere.setText(getString(R.string.data_intoarcere, dataIntoarcere));
        }
    }

    public void salveazaCalatoria(View view) {
        Spinner spDestinatie = findViewById(R.id.destinatie_SP);
        EditText etBuget = findViewById(R.id.buget_ET);
        RadioGroup rgCazare = findViewById(R.id.cazare_RG);
        CompoundButton swConfirmata = findViewById(R.id.confirmata_SW);

        if (dataPlecare == null || dataIntoarcere == null) {
            afiseazaEroare(R.string.eroare_date);
            return;
        }
        if (dataIntoarcere.compareTo(dataPlecare) < 0) {
            afiseazaEroare(R.string.eroare_ordine);
            return;
        }
        double buget;
        try {
            buget = Double.parseDouble(etBuget.getText().toString());
        } catch (NumberFormatException e) {
            buget = 0;
        }
        if (buget <= 0) {
            afiseazaEroare(R.string.eroare_buget);
            return;
        }

        Oras oras = (Oras) spDestinatie.getSelectedItem();
        RadioButton rbCazare = findViewById(rgCazare.getCheckedRadioButtonId());
        Calatorie calatorie = new Calatorie(oras.getNume(), oras.getCodAeroport(), dataPlecare,
                dataIntoarcere, buget, rbCazare.getText().toString(), swConfirmata.isChecked());
        CalatoriiDB.getInstance(this).calatorieDao().insereaza(calatorie);
        finish();
    }

    private void afiseazaEroare(int mesaj) {
        Toast.makeText(this, mesaj, Toast.LENGTH_SHORT).show();
    }
}
