package com.example.simulasibillhotelsakina;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class HasilActivitySakina extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hasil_sakina);

        TextView tv = findViewById(R.id.tvHasil);

        tv.setText(
                "Nama Tamu : " + getIntent().getStringExtra("nama") +
                        "\nLama Inap : " + getIntent().getIntExtra("lama",0) +
                        "\nTipe Kamar : " + getIntent().getStringExtra("tipe") +
                        "\nBiaya Lain : " + getIntent().getIntExtra("lain",0) +
                        "\nBiaya Kotor : " + getIntent().getIntExtra("kotor",0) +
                        "\nDiskon : " + getIntent().getIntExtra("diskon",0) +
                        "\nBiaya Bersih : " + getIntent().getIntExtra("bersih",0)
        );
    }
}
