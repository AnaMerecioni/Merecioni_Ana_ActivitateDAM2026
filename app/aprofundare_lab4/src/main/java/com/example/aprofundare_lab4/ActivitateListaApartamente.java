package com.example.aprofundare_lab4;

import static android.app.Activity.RESULT_OK;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class ActivitateListaApartamente extends AppCompatActivity {
    ArrayList<Apartament> listaApartamente;
    ArrayAdapter<Apartament> adapter;
    int idModificat = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_activitate_lista_apartamente);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //iau lista trimisa din MainActivity
        Bundle bundle = getIntent().getExtras();
        listaApartamente = (ArrayList<Apartament>) bundle.getParcelable("lista");

        //leg lista de ListView printr-un adapter (afiseaza toString() pentru fiecare apartament)
        ListView lv = findViewById(R.id.apartamente_LV);
        //adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaApartamente);
        adapter = new ApartamentAdapter(listaApartamente, this, R.layout.row_apartament);
        lv.setAdapter(adapter);

        //click pe un element -> il afisez in Toast
        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Apartament apartament = listaApartamente.get(position);
                Toast.makeText(ActivitateListaApartamente.this, apartament.toString(), Toast.LENGTH_SHORT).show();
                /*inloc toast ul cu o activitate de modificare a acelui continut care era afisat in toast
                //deschid activitatea de adaugare si ii trimit apartamentul selectat
Intent it = new Intent(ActivitateListaApartamente.this, ActivitateApartament.class);
Bundle bundle = new Bundle();
bundle.putParcelable("apartament", listaApartamente.get(position));
it.putExtras(bundle);
idModificat = position;              //tin minte ce pozitie modific
startActivityForResult(it, 200);
                 */
            }
        });

        //click lung pe un element -> il sterg din lista si din ListView
        lv.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                listaApartamente.remove(position);
                adapter.notifyDataSetChanged();
                Toast.makeText(ActivitateListaApartamente.this, R.string.apartament_sters, Toast.LENGTH_SHORT).show();
                return true;
            }
        });
    }
}
@Override
protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
    super.onActivityResult(requestCode, resultCode, data);
    if (requestCode == 200 && resultCode == RESULT_OK && data != null) {
        Apartament apartament = data.getExtras().getParcelable("apartament");
        listaApartamente.set(idModificat, apartament);   //INLOCUIESC, nu adaug
        adapter.notifyDataSetChanged();
    }
}
