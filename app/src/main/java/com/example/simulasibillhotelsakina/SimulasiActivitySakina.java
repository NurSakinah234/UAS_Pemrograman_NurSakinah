package com.example.simulasibillhotelsakina;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class SimulasiActivitySakina extends AppCompatActivity {

    EditText edtNama, edtLama, edtBiayaLain;
    Spinner spTipe;
    Button btnHitung;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_simulasi_sakina);

        edtNama = findViewById(R.id.edtNama);
        edtLama = findViewById(R.id.edtLama);
        edtBiayaLain = findViewById(R.id.edtBiayaLain);
        spTipe = findViewById(R.id.spTipe);
        btnHitung = findViewById(R.id.btnHitung);

        String[] kamar = {"Standard Room", "Deluxe Room", "Suite Room"};
        spTipe.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, kamar));

        btnHitung.setOnClickListener(v -> hitung());
    }

    void hitung() {
        String nama = edtNama.getText().toString();
        int lama = Integer.parseInt(edtLama.getText().toString());
        int biayaLain = Integer.parseInt(edtBiayaLain.getText().toString());

        int tarif = 0;
        String tipe = spTipe.getSelectedItem().toString();

        if (tipe.equals("Standard Room")) tarif = 250000;
        else if (tipe.equals("Deluxe Room")) tarif = 350000;
        else tarif = 450000;

        int kotor = tarif * lama;
        int diskon = (kotor > 750000) ? kotor * 10 / 100 : 0;
        int pajak = kotor * 10 / 100;
        int bersih = (kotor - diskon) + pajak + biayaLain;

        Intent i = new Intent(this, HasilActivitySakina.class);
        i.putExtra("nama", nama);
        i.putExtra("lama", lama);
        i.putExtra("tipe", tipe);
        i.putExtra("lain", biayaLain);
        i.putExtra("kotor", kotor);
        i.putExtra("diskon", diskon);
        i.putExtra("bersih", bersih);
        startActivity(i);
    }
}
