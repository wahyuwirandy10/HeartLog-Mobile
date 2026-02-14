package com.example.heartlog;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DateFormat;
import java.util.Date;
import java.util.List;

public class InputPressureActivity extends AppCompatActivity {

    EditText edtSystolic, edtDiastolic, edtPulse;
    Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input_pressure);

        edtSystolic = findViewById(R.id.edtSystolic);
        edtDiastolic = findViewById(R.id.edtDiastolic);
        edtPulse = findViewById(R.id.edtPulse);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> {
            String systolic = edtSystolic.getText().toString();
            String diastolic = edtDiastolic.getText().toString();
            String pulse = edtPulse.getText().toString();

            if (systolic.isEmpty() || diastolic.isEmpty() || pulse.isEmpty()) {
                Toast.makeText(this, "Isi semua data terlebih dahulu", Toast.LENGTH_SHORT).show();
            } else {
                // Buat waktu sekarang
                String tanggalWaktu = DateFormat.getDateTimeInstance().format(new Date());

                // Simpan ke file JSON sebagai HistoryItem
                HistoryItem item = new HistoryItem("Tekanan Darah", systolic + "/" + diastolic, pulse + " bpm", tanggalWaktu);
                List<HistoryItem> list = HistoryStorage.loadHistoryList(this);
                list.add(item);
                HistoryStorage.saveHistoryList(this, list);

                Toast.makeText(this, "Data tekanan darah disimpan", Toast.LENGTH_SHORT).show();
                finish(); // Kembali ke menu utama
            }
        });
    }
}
