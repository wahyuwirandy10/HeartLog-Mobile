package com.example.heartlog;

import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

public class GrafikActivity extends AppCompatActivity {

    private LineChart chartTekanan, chartGula;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grafik);

        chartTekanan = findViewById(R.id.chartTekanan);
        chartGula = findViewById(R.id.chartGula);

        List<Entry> tekananEntries = new ArrayList<>();
        List<Entry> gulaEntries = new ArrayList<>();

        try {
            File file = new File(getFilesDir(), "history.json");
            Log.d("GrafikActivity", "File exists: " + file.exists());
            if (file.exists()) {
                FileInputStream fis = new FileInputStream(file);
                int size = fis.available();
                byte[] buffer = new byte[size];
                fis.read(buffer);
                fis.close();

                String json = new String(buffer, "UTF-8");
                Log.d("GrafikActivity", "JSON content: " + json);

                JSONArray array = new JSONArray(json);

                int tekananIndex = 0;
                int gulaIndex = 0;

                for (int i = 0; i < array.length(); i++) {
                    JSONObject obj = array.getJSONObject(i);
                    String jenis = obj.getString("jenis");
                    String nilai1 = obj.getString("nilai1");

                    if (jenis.equals("Tekanan Darah")) {
                        try {
                            int sistolik = Integer.parseInt(nilai1.split("/")[0]);
                            tekananEntries.add(new Entry(tekananIndex++, sistolik));
                        } catch (Exception e) {
                            Log.e("GrafikActivity", "Error parsing tekanan: " + nilai1, e);
                        }
                    } else if (jenis.equals("Gula Darah")) {
                        try {
                            float gula = Float.parseFloat(nilai1);
                            gulaEntries.add(new Entry(gulaIndex++, gula));
                        } catch (Exception e) {
                            Log.e("GrafikActivity", "Error parsing gula: " + nilai1, e);
                        }
                    }
                }
            } else {
                Log.e("GrafikActivity", "File riwayat.json tidak ditemukan");
            }
        } catch (Exception e) {
            Log.e("GrafikActivity", "Error membaca file riwayat.json", e);
        }

        // Tampilkan grafik tekanan darah
        if (tekananEntries.size() > 0) {
            LineDataSet tekananSet = new LineDataSet(tekananEntries, "Tekanan Darah (Sistolik)");
            tekananSet.setColor(Color.RED);
            tekananSet.setCircleColor(Color.RED);
            tekananSet.setValueTextColor(Color.WHITE);
            tekananSet.setValueFormatter(new ValueFormatter() {
                @Override
                public String getPointLabel(Entry entry) {
                    return (int) entry.getY() + " mmHg";
                }
            });

            chartTekanan.setData(new LineData(tekananSet));
            chartTekanan.getXAxis().setTextColor(Color.WHITE);
            chartTekanan.getAxisLeft().setTextColor(Color.WHITE);
            chartTekanan.getAxisRight().setTextColor(Color.WHITE);
            chartTekanan.getLegend().setTextColor(Color.WHITE);
            chartTekanan.getDescription().setTextColor(Color.WHITE);
            chartTekanan.setBackgroundColor(Color.BLACK);
            chartTekanan.invalidate();
        } else {
            Log.w("GrafikActivity", "Tidak ada data tekanan darah untuk ditampilkan");
        }

        // Tampilkan grafik gula darah
        if (gulaEntries.size() > 0) {
            LineDataSet gulaSet = new LineDataSet(gulaEntries, "Gula Darah");
            gulaSet.setColor(Color.BLUE);
            gulaSet.setCircleColor(Color.BLUE);
            gulaSet.setValueTextColor(Color.WHITE);
            gulaSet.setValueFormatter(new ValueFormatter() {
                @Override
                public String getPointLabel(Entry entry) {
                    return (int) entry.getY() + " mg/dL";
                }
            });

            chartGula.setData(new LineData(gulaSet));
            chartGula.getXAxis().setTextColor(Color.WHITE);
            chartGula.getAxisLeft().setTextColor(Color.WHITE);
            chartGula.getAxisRight().setTextColor(Color.WHITE);
            chartGula.getLegend().setTextColor(Color.WHITE);
            chartGula.getDescription().setTextColor(Color.WHITE);
            chartGula.setBackgroundColor(Color.BLACK);
            chartGula.invalidate();
        } else {
            Log.w("GrafikActivity", "Tidak ada data gula darah untuk ditampilkan");
        }
    }
}
