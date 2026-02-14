package com.example.heartlog;

import org.json.JSONException;
import org.json.JSONObject;

public class HistoryItem {
    private String jenis;
    private String nilai1;
    private String nilai2;
    private String tanggal;

    public HistoryItem(String jenis, String nilai1, String nilai2, String tanggal) {
        this.jenis = jenis;
        this.nilai1 = nilai1;
        this.nilai2 = nilai2;
        this.tanggal = tanggal;
    }

    public String getJenis() { return jenis; }
    public String getNilai1() { return nilai1; }
    public String getNilai2() { return nilai2; }
    public String getTanggal() { return tanggal; }

    // Convert HistoryItem ke JSONObject untuk simpan ke file
    public JSONObject toJSON() throws JSONException {
        JSONObject obj = new JSONObject();
        obj.put("jenis", jenis);
        obj.put("nilai1", nilai1);
        obj.put("nilai2", nilai2);
        obj.put("tanggal", tanggal);
        return obj;
    }

    // Buat HistoryItem dari JSONObject (untuk baca file)
    public static HistoryItem fromJSON(JSONObject obj) throws JSONException {
        return new HistoryItem(
                obj.getString("jenis"),
                obj.getString("nilai1"),
                obj.getString("nilai2"),
                obj.getString("tanggal")
        );
    }
}
