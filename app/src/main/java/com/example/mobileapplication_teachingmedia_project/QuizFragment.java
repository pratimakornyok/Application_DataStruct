package com.example.mobileapplication_teachingmedia_project;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.LayoutAnimationController;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

public class QuizFragment extends Fragment {

    private LinearLayout quizLayout;
    private String[] lessonTitles = LessonManager.TITLES;
    private TextView progressText;
    private ProgressBar progressBar;
    private SharedPreferences prefs;
    private Button resetButton;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_quiz, container, false);
        quizLayout = view.findViewById(R.id.quizLayout);
        resetButton = view.findViewById(R.id.reset_button);
        progressText = view.findViewById(R.id.overall_progress_text);
        progressBar = view.findViewById(R.id.overall_progress_bar);

        prefs = requireContext().getSharedPreferences("quiz_scores", Context.MODE_PRIVATE);

        resetButton.setOnClickListener(v -> showResetConfirmation());
        generateLessonCards();
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        checkAndShowToastOnReturn();
        generateLessonCards(); // โหลดข้อมูลใหม่เมื่อกลับมาที่หน้านี้
    }

    private void checkAndShowToastOnReturn() {
        for (int lesson = 0; lesson < lessonTitles.length; lesson++) {
            boolean justFinished = prefs.getBoolean("just_finished_lesson_" + lesson, false);
            if (justFinished) {
                Toast.makeText(getContext(), "คุณทำแบบทดสอบ " + lessonTitles[lesson] + " เสร็จแล้ว!", Toast.LENGTH_SHORT).show();
                prefs.edit().putBoolean("just_finished_lesson_" + lesson, false).apply();
                break;
            }
        }
    }

    private void generateLessonCards() {
        Context context = getContext();
        int passedCount = 0;
        quizLayout.removeAllViews(); // ล้างข้อมูลก่อนสร้างใหม่

        for (int i = 0; i < lessonTitles.length; i++) {
            int score = prefs.getInt("score_lesson_" + i, 0);
            if (score >= 3) passedCount++;

            // ✅ กำหนดสีพื้นหลังตามคะแนน
            int backgroundColor;
            if (score == 0) {
                backgroundColor = R.color.white_smoke; // ถ้ายังไม่ได้ทำแบบทดสอบ
            } else if (score >= 3) {
                backgroundColor = R.color.green_light; // ผ่านเกณฑ์
            } else {
                backgroundColor = R.color.red_light; // ไม่ผ่านเกณฑ์
            }

            TextView card = new TextView(context);
            card.setText(lessonTitles[i] + "\nคะแนน: " + score + "/5");
            card.setTextSize(18);
            card.setPadding(40, 50, 40, 50);
            card.setClickable(true);
            card.setFocusable(true);
            card.setBackgroundColor(ContextCompat.getColor(context, backgroundColor)); // ✅ ใช้สีที่เลือก

            // เมื่อกดที่การ์ดจะเปิดหน้าทำแบบทดสอบ
            int lessonNumber = i;
            card.setOnClickListener(v -> openQuizActivity(lessonNumber));

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 0, 0, 32);
            card.setLayoutParams(params);
            quizLayout.addView(card);
        }

        // อัปเดต Progress Bar
        progressText.setText("ความคืบหน้า: " + passedCount + " / " + lessonTitles.length + " บท");
        progressBar.setProgress(passedCount, true);
    }


    private void openQuizActivity(int lessonNumber) {
        Intent intent = new Intent(getContext(), QuizActivity.class);
        intent.putExtra("lesson_number", lessonNumber);
        intent.putExtra("lesson_title", lessonTitles[lessonNumber]);
        startActivity(intent);
    }

    private void showResetConfirmation() {
        DialogUtil.showCustomDialog(
                getContext(),
                "รีเซ็ตข้อมูล",
                "คุณต้องการล้างคะแนนทั้งหมดใช่หรือไม่?",
                "ใช่",
                "ยกเลิก",
                R.color.black,
                android.R.color.black,
                () -> {
                    SharedPreferences prefs = getContext().getSharedPreferences("quiz_scores", Context.MODE_PRIVATE);
                    prefs.edit().clear().apply();
                    quizLayout.removeAllViews();
                    generateLessonCards();
                }
        );
    }
}
