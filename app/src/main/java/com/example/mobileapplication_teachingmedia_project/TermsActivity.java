package com.example.mobileapplication_teachingmedia_project;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.List;

public class TermsActivity extends AppCompatActivity {
    private ViewPager2 viewPager;
    private OnboardingAdapter adapter;
    private Button btnNext, btnSkip;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ตรวจสอบว่าเคยเปิด Onboarding หรือยัง
        SharedPreferences preferences = getSharedPreferences("app_prefs", MODE_PRIVATE);
        boolean isFirstTime = preferences.getBoolean("isFirstTime", true);

        if (!isFirstTime) {
            // ถ้าไม่ใช่ครั้งแรก ข้ามไป MainActivity ทันที
            goToMainActivity();
            return;
        }

        setContentView(R.layout.activity_terms);

        viewPager = findViewById(R.id.viewPager);
        btnNext = findViewById(R.id.btnNext);
        btnSkip = findViewById(R.id.btnSkip);

        // สร้างรายการ Fragment สำหรับ Onboarding
        List<OnboardingFragment> fragments = new ArrayList<>();
        int totalPages = 3; // จำนวนหน้าทั้งหม
        fragments.add(OnboardingFragment.newInstance("Data Structures", "Efficiently store and organize data for optimal performance", R.mipmap.terms1_foreground, 1, totalPages));
        fragments.add(OnboardingFragment.newInstance("Algorithms", "Learn how to manipulate data structures with efficient algorithms", R.mipmap.terms1_foreground, 2, totalPages));
        fragments.add(OnboardingFragment.newInstance("Complexity Analysis", "Understand time and space complexity to optimize performance", R.mipmap.terms1_foreground, 3, totalPages));


        adapter = new OnboardingAdapter(this, fragments);
        viewPager.setAdapter(adapter);

        btnNext.setOnClickListener(v -> {
            if (viewPager.getCurrentItem() < fragments.size() - 1) {
                viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
            } else {
                finishOnboarding();
            }
        });

        btnSkip.setOnClickListener(v -> finishOnboarding());
    }

    private void finishOnboarding() {
        // บันทึกว่าผู้ใช้เคยเห็น Onboarding แล้ว
        SharedPreferences.Editor editor = getSharedPreferences("app_prefs", MODE_PRIVATE).edit();
        editor.putBoolean("isFirstTime", false);
        editor.apply();

        goToMainActivity();
    }

    private void goToMainActivity() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}
