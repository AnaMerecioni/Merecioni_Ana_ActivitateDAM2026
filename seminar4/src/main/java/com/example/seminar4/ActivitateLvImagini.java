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
    List<ImaginiMasina> lista = new ArrayList<>();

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

        List<String> linkuriImagini = new ArrayList<>();
        linkuriImagini.add("https://upload.wikimedia.org/wikipedia/commons/thumb/d/d4/Dacia_Logan_2023_Front_2_%28cropped%29.jpg/500px-Dacia_Logan_2023_Front_2_%28cropped%29.jpg");
        linkuriImagini.add("https://upload.wikimedia.org/wikipedia/commons/thumb/a/ab/Dacia_Duster_TCe_130_Extreme_%28III%29_%E2%80%93_f_13102024.jpg/500px-Dacia_Duster_TCe_130_Extreme_%28III%29_%E2%80%93_f_13102024.jpg");
        linkuriImagini.add("https://upload.wikimedia.org/wikipedia/commons/thumb/0/0e/2023_Dacia_Spring_1X7A6327_%282%29.jpg/500px-2023_Dacia_Spring_1X7A6327_%282%29.jpg");
        linkuriImagini.add("https://upload.wikimedia.org/wikipedia/commons/thumb/9/9c/Ford_Mustang_VII_GT_Rutesheimer_Autoschau_2025_DSC_9234.jpg/500px-Ford_Mustang_VII_GT_Rutesheimer_Autoschau_2025_DSC_9234.jpg");
        linkuriImagini.add("https://upload.wikimedia.org/wikipedia/commons/thumb/8/8a/2020_Volkswagen_Golf_Style_1.5_Front.jpg/500px-2020_Volkswagen_Golf_Style_1.5_Front.jpg");

        List<Bitmap> imagini = new ArrayList<>();

        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.myLooper());

        executor.execute(new Runnable() {
            @Override
            public void run() {
                for (String link : linkuriImagini) {
                    HttpURLConnection con = null;
                    try {
                        URL url = new URL(link);
                        con = (HttpURLConnection) url.openConnection();
                        con.setRequestProperty("User-Agent", "Mozilla/5.0");
                        InputStream is = con.getInputStream();
                        imagini.add(BitmapFactory.decodeStream(is));
                        is.close();
                    } catch (IOException e) {
                        Log.e("Imagini", "Eroare la " + link, e);
                        imagini.add(null);
                    } finally {
                        if (con != null) {
                            con.disconnect();
                        }
                    }
                }

                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        lista = new ArrayList<>();
                        lista.add(new ImaginiMasina("Dacia Logan - sedan compact romanesc", imagini.get(0), "https://en.wikipedia.org/wiki/Dacia_Logan"));
                        lista.add(new ImaginiMasina("Dacia Duster - SUV compact", imagini.get(1), "https://en.wikipedia.org/wiki/Dacia_Duster"));
                        lista.add(new ImaginiMasina("Dacia Spring - masina electrica urbana", imagini.get(2), "https://en.wikipedia.org/wiki/Dacia_Spring"));
                        lista.add(new ImaginiMasina("Ford Mustang - coupe sport american", imagini.get(3), "https://en.wikipedia.org/wiki/Ford_Mustang"));
                        lista.add(new ImaginiMasina("Volkswagen Golf - hatchback compact", imagini.get(4), "https://en.wikipedia.org/wiki/Volkswagen_Golf"));

                        ListView lv = findViewById(R.id.imagini);
                        AdaptorImagini adapter = new AdaptorImagini(getApplicationContext(), R.layout.layoutimagini, lista);
                        lv.setAdapter(adapter);
                    }
                });
            }
        });

        ListView lv = findViewById(R.id.imagini);
        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent it = new Intent(ActivitateLvImagini.this, ActivitateWeb.class);
                it.putExtra("link", lista.get(i).getLink());
                startActivity(it);
            }
        });
    }
}
