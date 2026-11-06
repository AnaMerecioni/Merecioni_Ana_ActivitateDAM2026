package com.example.seminar4;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.List;

public  class MasinaAdapter extends BaseAdapter {
private List<Masina> listaM=null;
private Context ctx;
private int resursaLayout;

    public MasinaAdapter(List<Masina> listaM, Context ctx, int resursaLayout) {
        this.listaM = listaM;
        this.ctx = ctx;
        this.resursaLayout = resursaLayout;
    }

    @Override
    public int getCount() {
        return listaM.size();
    }

    @Override
    public Object getItem(int i) {
        return listaM.get(i);
    }
    LayoutInflater infl=LayoutInflater.from(ctx);
    View v=infl.inflate(resursaLayout,viewGroup,false);

    TextView txt=v.nume_model_tw.findViewById(R.id.nume_model_tw);




    protected MasinaAdapter(Parcel in) {
    }
    public final Parcelable.Creator<MasinaAdapter> CREATOR = new Parcelable.Creator<MasinaAdapter>() {
        @Override
        public MasinaAdapter createFromParcel(Parcel in) {
            return new MasinaAdapter(in);
        }

        @Override
        public MasinaAdapter[] newArray(int size) {
            return new MasinaAdapter[size];
        }
    };

    /*@Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel dest, int flags) {
    }*/
}
