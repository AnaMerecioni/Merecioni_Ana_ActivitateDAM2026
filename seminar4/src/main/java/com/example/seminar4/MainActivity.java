package com.example.seminar4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    ArrayList<Masina> listaMasini = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnI = findViewById(R.id.imagini_BTN);
        btnI.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it = new Intent(MainActivity.this, ActivitateLvImagini.class);
                startActivity(it);
            }
        });
    }

public void deschideAdaugare(View view)
{
    Intent it = new Intent(this, ActivitateMasina.class);
    startActivityForResult(it, 100);}

public void deschideAdaugareAI(View view)
{
    Intent it = new Intent(this, ActivitateMasinaAI.class);
    startActivityForResult(it, 101);
}

@Override
public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data)
{
    super.onActivityResult(requestCode, resultCode, data);
    if ((requestCode == 100 || requestCode == 101) && resultCode == RESULT_OK && data != null)
    {
        Bundle bundle = data.getExtras();
        Masina masina = bundle.getParcelable("masina");
        listaMasini.add(masina);

        Toast.makeText(this, masina.toString(), Toast.LENGTH_LONG).show();
        TextView tv = findViewById(R.id.masina_TV);
        tv.setText(masina.toString());


    }
}
public void deschideLista(View view)
{
    Intent it = new Intent(this, ActivitateListView.class);
    Bundle bundle = new Bundle();
    bundle.putParcelableArrayList("lista", listaMasini);
    it.putExtras(bundle);
    startActivity(it);
}
    public void citesteDinFisier(View view) {
        try {
            FileInputStream fis = openFileInput("masini.txt");
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader reader = new BufferedReader(isr);
            String mesaj = "";
            String linie;
            while ((linie = reader.readLine()) != null)
            {
                mesaj = mesaj + linie + "\n";
            }
            Toast.makeText(this, mesaj,Toast.LENGTH_LONG).show();
            fis.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void salveazaInFisier(Masina masina) {
        try{
            FileOutputStream fos;
            fos = openFileOutput("masini.txt", MODE_PRIVATE);
            fos.write(masina.toString().getBytes());
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
