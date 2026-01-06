package com.example.simulasibillhotelsakina;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivitySakina extends AppCompatActivity {

    Button btnSimulasi, btnPetunjuk, btnTentang, btnExit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_sakina);

        btnSimulasi = findViewById(R.id.btnSimulasi);
        btnPetunjuk = findViewById(R.id.btnPetunjuk);
        btnTentang = findViewById(R.id.btnTentang);
        btnExit = findViewById(R.id.btnExit);

        btnSimulasi.setOnClickListener(v ->
                startActivity(new Intent(this, SimulasiActivitySakina.class)));

        btnPetunjuk.setOnClickListener(v ->
                startActivity(new Intent(this, PetunjukActivitySakina.class)));

        btnTentang.setOnClickListener(v ->
                startActivity(new Intent(this, TentangActivitySakina.class)));

        btnExit.setOnClickListener(v -> finish());
    }
}
