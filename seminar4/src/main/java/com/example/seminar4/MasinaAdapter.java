package com.example.seminar4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class MasinaAdapter extends BaseAdapter {
    private List<Masina> listaM;
    private Context ctx;
    private int resursaLayout;

    public MasinaAdapter(List<Masina> listaM, Context ctx, int resursaLayout) {
        this.listaM = listaM;
        this.ctx = ctx;
        this.resursaLayout = resursaLayout;
    }

    @Override public int getCount() { return listaM.size(); }
    @Override public Object getItem(int i) { return listaM.get(i); }
    @Override public long getItemId(int i) { return i; }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        View v = LayoutInflater.from(ctx).inflate(resursaLayout, viewGroup, false);
        TextView txt = v.findViewById(R.id.nume_model_tw);
        txt.setText(listaM.get(i).toString());
        return v;
    }
}