package com.example.seminar4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    List<Maasina> listaM=new List<>();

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
    }

    public void iauDate(View view) {
        EditText et = findViewById(R.id.id_nume_ET);
        CheckBox cb = findViewById(R.id.eStudent_CB);
        String nume = et.getText().toString();
        Boolean eStudent = cb.isChecked();
    }
    public void salvezMasina(View view) {
        Masina masina = new Masina(this.getString(R.string.model), this.getString(R.string.marca), esteNoua, combustibil, nota, areAer);

        Intent it = new Intent();
        Bundle bundle = new Bundle();
        bundle.putSerializable("masina", masina);
        it.putExtras(bundle);
        setResult(RESULT_OK, it);
        finish();
        listaM.add(masina);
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
            Masina masina = (Masina) bundle.getSerializable("masina");
            Toast.makeText(this, masina.toString(), Toast.LENGTH_LONG).show();
            TextView tv = findViewById(R.id.masina_TV);
            tv.setText(masina.toString());
        }
    }
}