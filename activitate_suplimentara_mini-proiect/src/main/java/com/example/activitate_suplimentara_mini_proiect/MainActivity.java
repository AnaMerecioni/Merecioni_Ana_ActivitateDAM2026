package com.example.activitate_suplimentara_mini_proiect;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ListView;

import androidx.appcompat.app.AlertDialog;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends ActivitateBaza {
    private final List<Calatorie> listaCalatorii = new ArrayList<>();
    private CalatorieAdapter adapter;
    private CalatorieDao dao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        pregatesteEcran(R.layout.activity_main, false);

        dao = CalatoriiDB.getInstance(this).calatorieDao();
        adapter = new CalatorieAdapter(this, listaCalatorii);

        ListView lv = findViewById(R.id.calatorii_LV);
        lv.setAdapter(adapter);
        lv.setEmptyView(findViewById(R.id.gol_TV));
        lv.setOnItemClickListener((parent, view, position, id) -> {
            Intent it = new Intent(this, ActivitateDetalii.class);
            it.putExtra(ActivitateDetalii.ID_CALATORIE, listaCalatorii.get(position).getId());
            startActivity(it);
        });
        lv.setOnItemLongClickListener((parent, view, position, id) -> {
            confirmaStergerea(listaCalatorii.get(position));
            return true;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        incarcaCalatorii();
    }

    private void incarcaCalatorii() {
        listaCalatorii.clear();
        listaCalatorii.addAll(Setari.isDupaBuget(this)
                ? dao.selecteazaDupaBuget() : dao.selecteazaDupaData());
        adapter.notifyDataSetChanged();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.meniu_principal, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.setari) {
            startActivity(new Intent(this, ActivitateSetari.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    public void deschideAdaugare(View view) {
        startActivity(new Intent(this, ActivitateAdaugare.class));
    }

    private void confirmaStergerea(Calatorie calatorie) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.sterge_titlu)
                .setMessage(getString(R.string.sterge_mesaj, calatorie.getDestinatie()))
                .setPositiveButton(R.string.sterge, (dialog, which) -> {
                    dao.sterge(calatorie);
                    incarcaCalatorii();
                })
                .setNegativeButton(R.string.renunta, null)
                .show();
    }
}
