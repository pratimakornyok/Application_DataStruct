package com.example.mobileapplication_teachingmedia_project;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class LessonAdapter extends ArrayAdapter<String> implements Filterable {
    private Context context;
    private String[] titles;
    public LessonAdapter(Context context, String[] titles) {
        super(context, R.layout.lesson_item, titles);
        this.context = context;
        this.titles = titles;
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.lesson_item, parent, false);
        }

        TextView title = convertView.findViewById(R.id.lessonTitle);
        title.setText(titles[position]);

        return convertView;
    }
}
