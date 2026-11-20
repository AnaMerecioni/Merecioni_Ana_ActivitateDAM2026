package com.example.seminar4;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ActivitateLvImagini extends AppCompatActivity {
    List<ImaginiMasina> listaImagini = new ArrayList<>();
    AdaptorImagini adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activitate_lv_imagini);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 1. datele: text afisat, link imagine, link detalii
        listaImagini.add(new ImaginiMasina("Dacia Logan - sedan compact romanesc",
                "https://upload.wikimedia.org/wikipedia/commons/thumb/d/d4/Dacia_Logan_2023_Front_2_%28cropped%29.jpg/500px-Dacia_Logan_2023_Front_2_%28cropped%29.jpg",
                "https://en.wikipedia.org/wiki/Dacia_Logan"));
        listaImagini.add(new ImaginiMasina("Dacia Duster - SUV compact",
                "https://upload.wikimedia.org/wikipedia/commons/thumb/a/ab/Dacia_Duster_TCe_130_Extreme_%28III%29_%E2%80%93_f_13102024.jpg/500px-Dacia_Duster_TCe_130_Extreme_%28III%29_%E2%80%93_f_13102024.jpg",
                "https://en.wikipedia.org/wiki/Dacia_Duster"));
        listaImagini.add(new ImaginiMasina("Dacia Spring - masina electrica urbana",
                "https://upload.wikimedia.org/wikipedia/commons/thumb/0/0e/2023_Dacia_Spring_1X7A6327_%282%29.jpg/500px-2023_Dacia_Spring_1X7A6327_%282%29.jpg",
                "https://en.wikipedia.org/wiki/Dacia_Spring"));
        listaImagini.add(new ImaginiMasina("Ford Mustang - coupe sport american",
                "https://upload.wikimedia.org/wikipedia/commons/thumb/9/9c/Ford_Mustang_VII_GT_Rutesheimer_Autoschau_2025_DSC_9234.jpg/500px-Ford_Mustang_VII_GT_Rutesheimer_Autoschau_2025_DSC_9234.jpg",
                "https://en.wikipedia.org/wiki/Ford_Mustang"));
        listaImagini.add(new ImaginiMasina("Volkswagen Golf - hatchback compact",
                "https://upload.wikimedia.org/wikipedia/commons/thumb/8/8a/2020_Volkswagen_Golf_Style_1.5_Front.jpg/500px-2020_Volkswagen_Golf_Style_1.5_Front.jpg",
                "https://en.wikipedia.org/wiki/Volkswagen_Golf"));

        // 2. ListView + adapter
        ListView lv = findViewById(R.id.imagine_LV);
        adapter = new AdaptorImagini(this, listaImagini, R.layout.layoutimagini);
        lv.setAdapter(adapter);

        // 3. click pe rand -> ActivitateWeb cu linkul de detalii
        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent it = new Intent(ActivitateLvImagini.this, ActivitateWeb.class);
                it.putExtra("link", listaImagini.get(i).getLink());
                startActivity(it);
            }
        });

        // 4. descarc imaginile pe alt fir
        descarcaImagini();
    }

    private void descarcaImagini() {
        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());
        executor.execute(new Runnable() {
            @Override
            public void run() {
                for (ImaginiMasina im : listaImagini) {
                    try {
                        URL url = new URL(im.getUrlImagine());
                        HttpURLConnection con = (HttpURLConnection) url.openConnection();
                        con.setRequestProperty("User-Agent", "Mozilla/5.0");
                        InputStream is = con.getInputStream();
                        Bitmap bmp = BitmapFactory.decodeStream(is);
                        is.close();
                        con.disconnect();
                        im.setImag(bmp);
                    } catch (IOException e) {
                        Log.e("Imagini", "Eroare la " + im.getUrlImagine(), e);
                    }
                }
                // inapoi pe firul principal ca sa actualizez ecranul
                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        adapter.notifyDataSetChanged();
                    }
                });
            }
        });
    }
}
