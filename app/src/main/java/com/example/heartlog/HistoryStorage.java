package com.example.heartlog;

import android.content.Context;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class HistoryStorage {

    private static final String FILE_NAME = "history.json";

    // Simpan list HistoryItem ke file JSON
    public static void saveHistoryList(Context context, List<HistoryItem> list) {
        JSONArray jsonArray = new JSONArray();
        try {
            for (HistoryItem item : list) {
                jsonArray.put(item.toJSON());
            }
            String jsonString = jsonArray.toString();
            try (FileOutputStream fos = context.openFileOutput(FILE_NAME, Context.MODE_PRIVATE)) {
                fos.write(jsonString.getBytes());
            }
        } catch (JSONException | IOException e) {
            e.printStackTrace();
        }
    }

    // Baca list HistoryItem dari file JSON
    public static List<HistoryItem> loadHistoryList(Context context) {
        List<HistoryItem> list = new ArrayList<>();
        try {
            File file = new File(context.getFilesDir(), FILE_NAME);
            if (!file.exists()) return list;  // file belum ada, return list kosong

            StringBuilder jsonBuilder = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(file)))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    jsonBuilder.append(line);
                }
            }
            JSONArray jsonArray = new JSONArray(jsonBuilder.toString());
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                list.add(HistoryItem.fromJSON(obj));
            }
        } catch (JSONException | IOException e) {
            e.printStackTrace();
        }
        return list;
    }
}
