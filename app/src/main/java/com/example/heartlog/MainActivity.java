package com.example.heartlog;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnTekanan, btnGula, btnRiwayat, btnGrafik;  // Tambahkan btnGrafik di sini

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi tombol
        btnTekanan = findViewById(R.id.btnTekanan);
        btnGula = findViewById(R.id.btnGula);
        btnRiwayat = findViewById(R.id.btnRiwayat);
        btnGrafik = findViewById(R.id.btnGrafik);  // Inisialisasi btnGrafik

        btnTekanan.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, InputPressureActivity.class);
            startActivity(intent);
        });

        btnGula.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, InputGulaActivity.class);
            startActivity(intent);
        });

        btnRiwayat.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, HistoryActivity.class);
            startActivity(intent);
        });

        btnGrafik.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, GrafikActivity.class);
            startActivity(intent);
        });
    }
}
