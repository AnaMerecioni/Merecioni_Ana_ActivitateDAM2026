package com.example.aprofundare_lab4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ArrayList<Apartament> listaApartamente = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void deschideAdaugare(View view)
    {
        Intent it = new Intent(this, ActivitateApartament.class);
        startActivityForResult(it, 100);//request code - stiu de la care activitate primesc rasp
    }

    public void deschideLista(View view)
    {
        Intent it = new Intent(this, ActivitateListaApartamente.class);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("lista", listaApartamente);//trimit toata lista
        it.putExtras(bundle);
        startActivity(it);
    }
/*
    public void deschideAdaugareAI(View view)
    {
        Intent it = new Intent(this, ActivitateApartamentAI.class);
        startActivityForResult(it, 101);
    }*/
@Override
public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data)
{
    super.onActivityResult(requestCode, resultCode, data);
    if ((requestCode == 100 || requestCode == 101) && resultCode == RESULT_OK && data != null)
    {
        Bundle bundle = data.getExtras();
        Apartament apartament = (Apartament) bundle.getParcelable("apartament");
        //il pastrez in lista
        listaApartamente.add(apartament);

        //il afisez prin toast si in TextView
        Toast.makeText(this, apartament.toString(), Toast.LENGTH_LONG).show();
        TextView tv = findViewById(R.id.apartament_TV);//R.idap- iau spatiul ala de pe ecran ca sa pot pune ceva in el
        tv.setText(apartament.toString());
    }
}
}