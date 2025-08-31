package com.example.mobileapplication_teachingmedia_project;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            SharedPreferences prefs = getSharedPreferences("AppPrefs", MODE_PRIVATE);
            boolean hasAcceptedTerms = prefs.getBoolean("AcceptedTerms", false);

            if (hasAcceptedTerms) {
                // ถ้ายอมรับข้อตกลงแล้ว ให้ไปที่หน้า MainActivity
                startActivity(new Intent(SplashActivity.this, MainActivity.class));
            } else {
                // ถ้ายังไม่ยอมรับ ให้ไปที่หน้า TermsActivity
                startActivity(new Intent(SplashActivity.this, TermsActivity.class));
            }

            finish();
        }, 2000); // แสดง Splash 2 วินาที
    }
}
