package com.example.heartlog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder> {

    private List<HistoryItem> historyList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public HistoryAdapter(List<HistoryItem> historyList) {
        this.historyList = historyList;
    }

    @NonNull
    @Override
    public HistoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_history, parent, false);
        return new HistoryViewHolder(view, listener);
    }

    @Override
    public void onBindViewHolder(@NonNull HistoryViewHolder holder, int position) {
        HistoryItem item = historyList.get(position);
        holder.tvJenis.setText(item.getJenis());
        holder.tvNilai1.setText(item.getNilai1());
        holder.tvNilai2.setText(item.getNilai2());
        holder.tvTanggal.setText(item.getTanggal());
    }

    @Override
    public int getItemCount() {
        return historyList.size();
    }

    static class HistoryViewHolder extends RecyclerView.ViewHolder {
        TextView tvJenis, tvNilai1, tvNilai2, tvTanggal;

        public HistoryViewHolder(@NonNull View itemView, OnItemClickListener listener) {
            super(itemView);
            tvJenis = itemView.findViewById(R.id.tvJenis);
            tvNilai1 = itemView.findViewById(R.id.tvNilai1);
            tvNilai2 = itemView.findViewById(R.id.tvNilai2);
            tvTanggal = itemView.findViewById(R.id.tvTanggal);

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    int pos = getAdapterPosition();
                    if (pos != RecyclerView.NO_POSITION) {
                        listener.onItemClick(pos);
                    }
                }
            });
        }
    }
}
