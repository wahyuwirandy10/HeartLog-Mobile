package com.example.heartlog;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DateFormat;
import java.util.Date;
import java.util.List;

public class InputGulaActivity extends AppCompatActivity {

    private EditText etTanggal, etWaktu, etGula;
    private Button btnSimpan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input_gula);

        etTanggal = findViewById(R.id.etTanggal);
        etWaktu = findViewById(R.id.etWaktu);
        etGula = findViewById(R.id.etGula);
        btnSimpan = findViewById(R.id.btnSimpan);

        // Isi otomatis tanggal dan waktu sekarang
        etTanggal.setText(DateFormat.getDateInstance().format(new Date()));
        etWaktu.setText(DateFormat.getTimeInstance().format(new Date()));

        btnSimpan.setOnClickListener(v -> {
            String tanggal = etTanggal.getText().toString();
            String waktu = etWaktu.getText().toString();
            String gula = etGula.getText().toString();

            if (tanggal.isEmpty() || waktu.isEmpty() || gula.isEmpty()) {
                Toast.makeText(this, "Harap lengkapi semua data", Toast.LENGTH_SHORT).show();
            } else {
                // Gabungkan tanggal dan waktu
                String waktuLengkap = tanggal + " " + waktu;

                // Buat item dan simpan ke history
                HistoryItem item = new HistoryItem("Gula Darah", gula, "", waktuLengkap);
                List<HistoryItem> list = HistoryStorage.loadHistoryList(this);
                list.add(item);
                HistoryStorage.saveHistoryList(this, list);

                Toast.makeText(this, "Data gula darah berhasil disimpan", Toast.LENGTH_SHORT).show();
                finish(); // kembali ke halaman utama
            }
        });
    }
}
