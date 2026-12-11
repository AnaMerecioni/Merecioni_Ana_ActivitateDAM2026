package com.example.seminar4;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class ActivitateListView extends AppCompatActivity {

    ArrayList<Masina> listaMasini;
    ArrayAdapter<Masina> adapter;
    MasinaDao dao;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activitate_list_view);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Bundle bundle=getIntent().getExtras();
        listaMasini = bundle.getParcelableArrayList("lista");

        dao = MasiniDB.getInstance(this).masinaDao();
        List<Masina> dinBaza = dao.selecteazaToate();
        for (Masina m : dinBaza) {
            boolean exista = false;
            for (Masina x : listaMasini) {
                if (x.getId() == m.getId()) {
                    exista = true;
                }
            }
            if (!exista) {
                listaMasini.add(m);
            }
        }
        int total = dao.numara();
        List<Masina> masinaBaza = dao.selecteazaDupaMarca("Dacia");
        Toast.makeText(this,total+ masinaBaza.size(), Toast.LENGTH_LONG).show();

        //iau locul de pe ecran al list view ului, imi fac un adaptor care primeste activ curenta, cum arata un rand, si lista si adaptorul asta il dau listview ului care stie cum sa ia din el
        ListView lv = findViewById(R.id.masini_LV);
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaMasini);
        lv.setAdapter(adapter);
        lv.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                //Masina masina = listaMasini.get(position);//am luat masina pe care s a apasat
                //Toast.makeText(ActivitateListView.this, masina.toString(), Toast.LENGTH_SHORT).show();
                Masina masina = listaMasini.get(position);
                SharedPreferences sp;
                sp = getSharedPreferences("favorite", MODE_PRIVATE);
                SharedPreferences.Editor editor = sp.edit();
                editor.putString(String.valueOf(masina.getId()), masina.toString());
                editor.commit();
                Toast.makeText(ActivitateListView.this,"Adaugata la favorite",Toast.LENGTH_SHORT).show();
                return true;
            }
        });

    }

}