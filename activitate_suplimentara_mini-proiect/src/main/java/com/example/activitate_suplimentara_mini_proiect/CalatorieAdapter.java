package com.example.activitate_suplimentara_mini_proiect;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class CalatorieAdapter extends BaseAdapter {
    private final Context context;
    private final List<Calatorie> lista;

    public CalatorieAdapter(Context context, List<Calatorie> lista) {
        this.context = context;
        this.lista = lista;
    }

    @Override
    public int getCount() {
        return lista.size();
    }

    @Override
    public Object getItem(int position) {
        return lista.get(position);
    }

    @Override
    public long getItemId(int position) {
        return lista.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View rand = convertView;
        if (rand == null) {
            rand = LayoutInflater.from(context).inflate(R.layout.row_calatorie, parent, false);
        }
        Calatorie calatorie = lista.get(position);

        TextView tvDestinatie = rand.findViewById(R.id.destinatie_TV);
        TextView tvPerioada = rand.findViewById(R.id.perioada_TV);
        TextView tvDetalii = rand.findViewById(R.id.detalii_TV);

        tvDestinatie.setText(calatorie.getDestinatie());
        tvPerioada.setText(context.getString(R.string.perioada,
                calatorie.getDataPlecare(), calatorie.getDataIntoarcere()));
        String stare = context.getString(calatorie.isConfirmata()
                ? R.string.confirmata : R.string.neconfirmata);
        tvDetalii.setText(context.getString(R.string.detalii_rand,
                calatorie.getBuget(), calatorie.getCazare(), stare));
        return rand;
    }
}
