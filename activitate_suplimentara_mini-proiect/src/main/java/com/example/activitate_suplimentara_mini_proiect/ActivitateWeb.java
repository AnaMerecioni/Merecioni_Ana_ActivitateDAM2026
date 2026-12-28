package com.example.activitate_suplimentara_mini_proiect;

import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class ActivitateWeb extends ActivitateBaza {
    public static final String ORAS = "oras";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        pregatesteEcran(R.layout.activity_web, true);

        String oras = getIntent().getStringExtra(ORAS);
        setTitle(oras);
        WebView web = findViewById(R.id.oras_WV);
        web.setWebViewClient(new WebViewClient());
        web.loadUrl("https://ro.wikipedia.org/wiki/" + Uri.encode(oras));
    }
}
