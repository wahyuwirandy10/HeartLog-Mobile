package com.example.heartlog;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class HistoryActivity extends AppCompatActivity implements HistoryAdapter.OnItemClickListener {

    RecyclerView recyclerView;
    HistoryAdapter adapter;
    List<HistoryItem> historyList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        recyclerView = findViewById(R.id.recyclerViewHistory);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        loadHistory();
    }

    private void loadHistory() {
        historyList = HistoryStorage.loadHistoryList(this);
        adapter = new HistoryAdapter(historyList);
        adapter.setOnItemClickListener(this);
        recyclerView.setAdapter(adapter);
    }

    // Handle klik item untuk edit atau hapus
    @Override
    public void onItemClick(int position) {
        HistoryItem item = historyList.get(position);

        String[] options = {"Edit", "Hapus"};
        new AlertDialog.Builder(this)
                .setTitle("Pilih aksi")
                .setItems(options, (dialog, which) -> {
                    if (which == 0) {
                        showEditDialog(position);
                    } else if (which == 1) {
                        showDeleteConfirmDialog(position);
                    }
                })
                .show();
    }

    private void showEditDialog(int position) {
        HistoryItem item = historyList.get(position);

        View view = LayoutInflater.from(this).inflate(R.layout.dialog_edit_history, null);
        EditText etJenis = view.findViewById(R.id.etJenis);
        EditText etNilai1 = view.findViewById(R.id.etNilai1);
        EditText etNilai2 = view.findViewById(R.id.etNilai2);
        EditText etTanggal = view.findViewById(R.id.etTanggal);

        etJenis.setText(item.getJenis());
        etNilai1.setText(item.getNilai1());
        etNilai2.setText(item.getNilai2());
        etTanggal.setText(item.getTanggal());

        new AlertDialog.Builder(this)
                .setTitle("Edit Data")
                .setView(view)
                .setPositiveButton("Simpan", (dialog, which) -> {
                    String newJenis = etJenis.getText().toString();
                    String newNilai1 = etNilai1.getText().toString();
                    String newNilai2 = etNilai2.getText().toString();
                    String newTanggal = etTanggal.getText().toString();

                    HistoryItem newItem = new HistoryItem(newJenis, newNilai1, newNilai2, newTanggal);
                    historyList.set(position, newItem);
                    HistoryStorage.saveHistoryList(this, historyList);
                    adapter.notifyItemChanged(position);
                    Toast.makeText(this, "Data berhasil diubah", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Batal", null)
                .show();
    }

    private void showDeleteConfirmDialog(int position) {
        new AlertDialog.Builder(this)
                .setTitle("Konfirmasi Hapus")
                .setMessage("Apakah Anda yakin ingin menghapus data ini?")
                .setPositiveButton("Ya", (dialog, which) -> {
                    historyList.remove(position);
                    HistoryStorage.saveHistoryList(this, historyList);
                    adapter.notifyItemRemoved(position);
                    Toast.makeText(this, "Data berhasil dihapus", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Batal", null)
                .show();
    }
}
