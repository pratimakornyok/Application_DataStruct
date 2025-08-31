package com.example.mobileapplication_teachingmedia_project;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.animation.LayoutAnimationController;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;


public class HomeFragment extends Fragment {

    private ListView lessonListView;

    private String[] lessonTitles = LessonManager.TITLES;

    private static final String PREF_NAME = "lesson_progress";

    @Override
    public void onResume() {
        super.onResume();
        if (getView() == null) return;

        ListView lessonListView = requireView().findViewById(R.id.lesson_list);
        if (lessonListView == null) return;

        loadLesson(lessonListView);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        lessonListView = view.findViewById(R.id.lesson_list);

        loadLesson(lessonListView);

        lessonListView.setOnItemClickListener((parent, itemView, position, id) -> {
            SharedPreferences prefs = requireContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
            prefs.edit()
                    .putBoolean("lesson_read_" + position, true)
                    .apply();

            Intent intent = new Intent(getActivity(), LessonDetailActivity.class);
            intent.putExtra("lessonIndex", position);
            startActivity(intent);
        });
        return view;
    }

    private void loadLesson(ListView listView) {
        LessonAdapter adapter = new LessonAdapter(requireContext(), lessonTitles);
        listView.setAdapter(adapter);
    }
}