package com.example.aprofundare_lab4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class ActivitateApartament extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_activitate_apartament);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
            //ca sa modific unul primit
            Intent it = getIntent();
            if (it.hasExtra("apartament")) {
                Apartament apartament = it.getExtras().getParcelable("apartament");

                EditText etAdresa = findViewById(R.id.adresa_ET);
                RadioGroup rgOras = findViewById(R.id.oras_RG);
                CheckBox cbBalcon = findViewById(R.id.balcon_CB);
                Spinner spCamere = findViewById(R.id.camere_SP);
                RatingBar rbNota = findViewById(R.id.nota_RB);
                Switch swMobilat = findViewById(R.id.mobilat_SW);

                etAdresa.setText(apartament.getAdresa());
                cbBalcon.setChecked(apartament.isAreBalcon());
                rbNota.setRating(apartament.getNota());
                swMobilat.setChecked(apartament.isEsteMobilat());

                //bifez RadioButton-ul care are textul orasului
                for (int i = 0; i < rgOras.getChildCount(); i++) {
                    RadioButton rb = (RadioButton) rgOras.getChildAt(i);
                    if (rb.getText().toString().equals(apartament.getOras())) {
                        rb.setChecked(true);
                    }
                }

                //selectez in Spinner elementul cu numarul de camere
                for (int i = 0; i < spCamere.getCount(); i++) {
                    if (spCamere.getItemAtPosition(i).toString().equals(apartament.getNrCamere())) {
                        spCamere.setSelection(i);
                    }
                }
            }
        });
    }
    public void salveazaApartament(View view)
    {
        //preiau view-urile din layout
        EditText etAdresa = findViewById(R.id.adresa_ET);
        RadioGroup rgOras = findViewById(R.id.oras_RG);
        CheckBox cbBalcon = findViewById(R.id.balcon_CB);
        Spinner spCamere = findViewById(R.id.camere_SP);
        RatingBar rbNota = findViewById(R.id.nota_RB);
        Switch swMobilat = findViewById(R.id.mobilat_SW);

        String adresa = etAdresa.getText().toString();
        if (adresa.isEmpty())
        {
            Toast.makeText(this, R.string.eroare_adresa, Toast.LENGTH_SHORT).show();
            return;
        }
        //orasul = textul radio button-ului selectat
        RadioButton rbOras = findViewById(rgOras.getCheckedRadioButtonId());
        String oras = rbOras.getText().toString();
        boolean areBalcon = cbBalcon.isChecked();
        String nrCamere = spCamere.getSelectedItem().toString();
        float nota = rbNota.getRating();
        boolean esteMobilat = swMobilat.isChecked();

        //creez obiectul din datele introduse
        Apartament apartament = new Apartament(adresa, oras, areBalcon, nrCamere, nota, esteMobilat);

        //intorc obiectul prin bundle (Apartament e Serializable)
        Intent it = new Intent();
        Bundle bundle = new Bundle();
        bundle.putParcelable("apartament", apartament);
        it.putExtras(bundle);
        setResult(RESULT_OK, it);
        finish();
    }
}