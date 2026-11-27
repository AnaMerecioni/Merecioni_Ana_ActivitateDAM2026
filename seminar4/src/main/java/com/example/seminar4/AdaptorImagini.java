package com.example.seminar4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class AdaptorImagini extends BaseAdapter {
    private Context ctx;
    private int resursaLayout;
    private List<ImaginiMasina> lista;

    public AdaptorImagini(Context ctx, int resursaLayout, List<ImaginiMasina> lista) {
        this.ctx = ctx;
        this.resursaLayout = resursaLayout;
        this.lista = lista;
    }

    @Override
    public int getCount() {
        return lista.size();
    }

    @Override
    public Object getItem(int i) {
        return lista.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        View v = LayoutInflater.from(ctx).inflate(resursaLayout, viewGroup, false);
        ImageView imagineIV = v.findViewById(R.id.imagineIV);
        TextView descriereTV = v.findViewById(R.id.descriereTV);

        ImaginiMasina im = lista.get(i);
        imagineIV.setImageBitmap(im.getImagine());
        descriereTV.setText(im.getTextAfisat());
        return v;
    }
}
