package com.example.mobileapplication_teachingmedia_project;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;


public class LessonDetailActivity extends AppCompatActivity implements View.OnClickListener {

    // ข้อมูลของแต่ละบทเรียน
    private TextView lessonTitle, lessonContent;
    private Button  prevButton, nextButton, backToMainButton;

    private int currentLesson = 0;
    private final int lessonLength = LessonData.getLessonDataSize();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lesson_detail);

        // เชื่อมโยง UI
        setUpGUI();

        Intent i = getIntent();
        currentLesson = (i.getIntExtra("lessonIndex", 1));

        // โหลดข้อมูลบทเรียน
        updateLesson(currentLesson);

    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.prev_button) {
            if (currentLesson > 0) {
                currentLesson--;
                updateLesson(currentLesson);
            }
        } else if (id == R.id.next_button) {
            if (currentLesson < lessonLength) {
                currentLesson++;
                SharedPreferences prefs = getSharedPreferences("lesson_progress", MODE_PRIVATE);
                prefs.edit()
                        .putBoolean("lesson_read_" + currentLesson, true)
                        .apply();
                updateLesson(currentLesson);

            }
        } else if (id == R.id.back_to_main) {
            finish();
        }
    }

    private void updateNavigationButtons(int lessonNumber) {
        prevButton.setVisibility(lessonNumber > 0 ? View.VISIBLE : View.GONE); // บทที่ 1 (index 0) ซ่อน Prev
        nextButton.setVisibility(lessonNumber < lessonLength - 1 ? View.VISIBLE : View.GONE); // บทสุดท้ายซ่อน Next
    }




    // อัปเดตข้อมูลบทเรียนปัจจุบัน
    private void updateLesson(int lessonNumber) {
        String[] data = LessonData.getLessonData(lessonNumber);
        if (data != null) {
            lessonTitle.setText(Html.fromHtml(data[0]));
            lessonContent.setText(Html.fromHtml(data[1]));

            // **เลื่อน ScrollView ไปด้านบนสุด**
            ScrollView lessonScrollView = findViewById(R.id.lesson_scroll_view);
            lessonScrollView.post(() -> lessonScrollView.smoothScrollTo(0, 0));

            updateNavigationButtons(lessonNumber);
        }
    }

    private void setUpGUI() {
        lessonTitle = findViewById(R.id.lesson_title);
        lessonContent = findViewById(R.id.lesson_content);
        prevButton = findViewById(R.id.prev_button);
        nextButton = findViewById(R.id.next_button);
        backToMainButton = findViewById(R.id.back_to_main);
        prevButton.setOnClickListener(this);
        nextButton.setOnClickListener(this);
        backToMainButton.setOnClickListener(this);
    }


}