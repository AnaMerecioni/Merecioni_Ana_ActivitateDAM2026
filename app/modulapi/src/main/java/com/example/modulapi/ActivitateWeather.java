package com.example.modulapi;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ActivitateWeather extends AppCompatActivity {
    private String API;

    private EditText etOras;
    private Spinner spnZile;
    private TextView tvRezultat;

    private final Executor executor = Executors.newSingleThreadExecutor();
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activitate_weather);
        API = getString(R.string.api_key);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etOras = findViewById(R.id.oras_EDT);
        spnZile = findViewById(R.id.zile_SPN);
        tvRezultat = findViewById(R.id.rezultat_TV);

        Button btnVreme = findViewById(R.id.api_BTN);
        btnVreme.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                afisVreme();
            }
        });
    }

    public void afisVreme() {
        String oras = etOras.getText().toString().trim();
        if (oras.isEmpty()) {
            Toast.makeText(this, "Introdu un oras", Toast.LENGTH_SHORT).show();
            return;
        }
        final String metoda = spnZile.getSelectedItemPosition() == 0 ? "1day" : "5day";

        executor.execute(new Runnable() {
            @Override
            public void run() {
                try {
                    String linkOras = "https://dataservice.accuweather.com/locations/v1/cities/search?q="
                            + URLEncoder.encode(oras, "UTF-8");
                    JSONArray orase = new JSONArray(rezLink(linkOras));
                    if (orase.length() == 0) {
                        handler.post(new Runnable() {
                            @Override
                            public void run() {
                                tvRezultat.setText("Orasul nu a fost gasit");
                            }
                        });
                        return;
                    }
                    JSONObject primulOras = orase.getJSONObject(0);
                    String cheie = primulOras.getString("Key");
                    Log.d("Vreme", "Cheie oras: " + cheie);

                    String linkVreme = "https://dataservice.accuweather.com/forecasts/v1/daily/"
                            + metoda + "/" + cheie + "?metric=true";
                    JSONObject raspuns = new JSONObject(rezLink(linkVreme));
                    JSONArray zile = raspuns.getJSONArray("DailyForecasts");

                    StringBuilder sb = new StringBuilder();
                    sb.append("Cheie oras: ").append(cheie).append("\n\n");
                    for (int i = 0; i < zile.length(); i++) {
                        JSONObject zi = zile.getJSONObject(i);
                        String data = zi.getString("Date").substring(0, 10);
                        JSONObject temperatura = zi.getJSONObject("Temperature");
                        double min = temperatura.getJSONObject("Minimum").getDouble("Value");
                        double max = temperatura.getJSONObject("Maximum").getDouble("Value");
                        sb.append(data)
                                .append("  min: ").append(min).append("°C")
                                .append("  max: ").append(max).append("°C\n");
                    }
                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            tvRezultat.setText(sb.toString());
                        }
                    });
                } catch (Exception e) {
                    Log.e("Vreme", "Eroare", e);
                    handler.post(new Runnable() {
                        @Override
                        public void run() {
                            tvRezultat.setText("Eroare: " + e.getMessage());
                        }
                    });
                }
            }
        });
    }

    public String rezLink(String link) throws Exception {
        URL url = new URL(link);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestProperty("Authorization", "Bearer " + API);
        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder builder = new StringBuilder();
        String linie;
        while ((linie = reader.readLine()) != null) {
            builder.append(linie);
        }
        reader.close();
        conn.disconnect();
        return builder.toString();
    }
}
