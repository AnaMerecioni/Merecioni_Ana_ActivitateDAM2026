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
    private List<ImaginiMasina> listaImagini;
    private int resursaLayout;

    public AdaptorImagini(Context ctx, List<ImaginiMasina> listaImagini, int resursaLayout) {
        this.ctx = ctx;
        this.listaImagini = listaImagini;
        this.resursaLayout = resursaLayout;
    }

    @Override
    public int getCount() {
        return listaImagini.size();
    }

    @Override
    public Object getItem(int i) {
        return listaImagini.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        View v = LayoutInflater.from(ctx).inflate(resursaLayout, viewGroup, false);
        ImageView img = v.findViewById(R.id.imagine_row_IV);
        TextView descriere = v.findViewById(R.id.descriere_row_TV);

        ImaginiMasina im = listaImagini.get(i);
        descriere.setText(im.getTextAfisat());
        if (im.getImag() != null) {
            img.setImageBitmap(im.getImag());
        }
        return v;
    }
}
