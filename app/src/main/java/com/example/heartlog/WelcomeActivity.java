package com.example.heartlog;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        // Ambil nama dari intent
        String userName = getIntent().getStringExtra("USER_NAME");

        // Tampilkan ke TextView
        TextView tvWelcomeText = findViewById(R.id.tvWelcomeText);
        if (userName != null && !userName.isEmpty()) {
            tvWelcomeText.setText("Selamat datang, " + userName);
        }

        Button btnStart = findViewById(R.id.btnStart);
        btnStart.setOnClickListener(view -> {
            Intent toMain = new Intent(WelcomeActivity.this, MainActivity.class);
            startActivity(toMain);
            finish();
        });
    }
}
