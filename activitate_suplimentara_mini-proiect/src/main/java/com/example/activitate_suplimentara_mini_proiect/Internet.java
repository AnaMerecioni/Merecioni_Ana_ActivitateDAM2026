package com.example.activitate_suplimentara_mini_proiect;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class Internet {

    public static String descarca(String link) throws IOException {
        HttpURLConnection conexiune = (HttpURLConnection) new URL(link).openConnection();
        conexiune.setConnectTimeout(15000);
        conexiune.setReadTimeout(30000);
        try {
            if (conexiune.getResponseCode() != HttpURLConnection.HTTP_OK) {
                throw new IOException("Cod raspuns " + conexiune.getResponseCode());
            }
            return citeste(conexiune.getInputStream());
        } finally {
            conexiune.disconnect();
        }
    }

    public static String citeste(InputStream stream) throws IOException {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            StringBuilder builder = new StringBuilder();
            String linie;
            while ((linie = reader.readLine()) != null) {
                builder.append(linie);
            }
            return builder.toString();
        }
    }
}
