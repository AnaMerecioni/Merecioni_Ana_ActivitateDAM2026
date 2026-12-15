package com.example.activitate_suplimentara_mini_proiect;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.appbar.MaterialToolbar;

public abstract class ActivitateBaza extends AppCompatActivity {

    protected void pregatesteEcran(int layout, boolean cuInapoi) {
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(layout);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets margini = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.ime());
            v.setPadding(margini.left, margini.top, margini.right, margini.bottom);
            return insets;
        });

        MaterialToolbar bara = findViewById(R.id.bara_TB);
        setSupportActionBar(bara);
        if (cuInapoi) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            bara.setNavigationOnClickListener(v -> finish());
        }
    }
}
