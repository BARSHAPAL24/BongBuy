package com.example.myapplication1.login;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication1.R;

public class SplashActivity extends AppCompatActivity {

    private static final long SPLASH_DURATION = 2000; // 2 seconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash); // proper splash layout

        // Show splash for 2 seconds, then navigate
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            showLoginSelection();
        }, 2000);
    }

    private void showLoginSelection() {
        Intent intent = new Intent(this, LoginSelectionActivity.class);
        startActivity(intent);
        finish();
    }
}
