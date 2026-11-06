package com.example.aprofundare_lab4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.RatingBar;
import android.widget.TextView;

import java.util.List;

public class ApartamentAdapter implements BaseAdapter {

    @Override
    public int getCount() {
        return 0;
    }

    @Override
    public Object getItem(int position) {
        return null;
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        return null;
    }
    private List<Apartament> apartamente;
    private Context ctx;
    private int resursaLayout;//cum arata un rand

    public ApartamentAdapter(List<Apartament> apartamente, Context ctx, int resursaLayout) {
        this.apartamente = apartamente;
        this.ctx = ctx;
        this.resursaLayout = resursaLayout;
    }
    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        //incarc layout-ul unui rand
        LayoutInflater inflater = LayoutInflater.from(ctx);
        View v = inflater.inflate(resursaLayout, viewGroup, false);
        //viewGroup -listview ul, false inca nu pune in listview
        //folosesc row ala din resurse ca sa fac in mare cum arata randul apoi ma duc la casutele exacte ca sa extrag datele
        TextView adresaTV = v.findViewById(R.id.adresa_row_TV);
        TextView orasTV = v.findViewById(R.id.oras_row_TV);
        TextView detaliiTV = v.findViewById(R.id.detalii_row_TV);
        RatingBar notaRB = v.findViewById(R.id.nota_row_RB);

        //iau apartamentul de pe randul i
        Apartament apartament = (Apartament) getItem(i);

        //pun datele lui in view-uri
        adresaTV.setText(apartament.getAdresa());
        orasTV.setText(apartament.getOras() + ", " + apartament.getNrCamere());

        String balcon = ctx.getString(R.string.fara_balcon);
        if (apartament.isAreBalcon()) {
            balcon = ctx.getString(R.string.cu_balcon);
        }
        String mobilat = ctx.getString(R.string.nemobilat);
        if (apartament.isEsteMobilat()) {
            mobilat = ctx.getString(R.string.mobilat);
        }
        detaliiTV.setText(balcon + ", " + mobilat);
        notaRB.setRating(apartament.getNota());

        return v;// dau randul listview ului

}
