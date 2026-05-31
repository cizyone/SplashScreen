package com.example.wassapp;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;

public class SplashScreenActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);

        int waktuLoading = 3000; // 3000ms = 3 detik

        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                // Alur: Pindah dari Splash menuju ke HomeActivity
                Intent intent = new Intent(SplashScreenActivity.this, HomeActivity.class);
                startActivity(intent);

                // Hancurkan SplashScreenActivity agar tidak bisa di-back
                finish();
            }
        }, waktuLoading);
    }
}