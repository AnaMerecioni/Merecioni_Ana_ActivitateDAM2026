package com.example.activitate_suplimentara_mini_proiect;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class ZborAdapter extends BaseAdapter {
    private final Context context;
    private final List<Zbor> lista;

    public ZborAdapter(Context context, List<Zbor> lista) {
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
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View rand = convertView;
        if (rand == null) {
            rand = LayoutInflater.from(context).inflate(R.layout.row_zbor, parent, false);
        }
        Zbor zbor = lista.get(position);

        TextView tvCompanie = rand.findViewById(R.id.companie_TV);
        TextView tvPret = rand.findViewById(R.id.pret_TV);
        TextView tvOrar = rand.findViewById(R.id.orar_TV);

        tvCompanie.setText(context.getString(R.string.companie_zbor,
                zbor.getCompanie(), zbor.getNumarZbor()));
        tvPret.setText(context.getString(R.string.suma, zbor.getPret()));
        tvOrar.setText(descriere(context, zbor));
        return rand;
    }

    public static String descriere(Context context, Zbor zbor) {
        String escale = zbor.getEscale() == 0
                ? context.getString(R.string.direct)
                : context.getResources().getQuantityString(R.plurals.escale,
                zbor.getEscale(), zbor.getEscale());
        return context.getString(R.string.orar_zbor, zbor.getPlecare(), zbor.getOraPlecare(),
                zbor.getSosire(), zbor.getOraSosire(),
                zbor.getDurata() / 60, zbor.getDurata() % 60, escale);
    }
}
