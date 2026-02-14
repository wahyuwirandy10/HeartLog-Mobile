package com.contoh.myhealthlog;

import android.content.Context;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class FileHelper {

    // Simpan teks ke file internal storage
    public static void saveToFile(Context context, String filename, String data) {
        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(context.openFileOutput(filename, Context.MODE_PRIVATE)))) {
            writer.write(data);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Baca teks dari file internal storage
    public static String readFromFile(Context context, String filename) {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(context.openFileInput(filename)))) {
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line).append("\n");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return sb.toString();
    }
}
