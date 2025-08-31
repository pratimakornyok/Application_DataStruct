package com.example.mobileapplication_teachingmedia_project;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class OnboardingFragment extends Fragment {
    private static final String ARG_TITLE = "title";
    private static final String ARG_DESCRIPTION = "description";
    private static final String ARG_IMAGE = "image";
    private static final String ARG_PAGE = "page";
    private static final String ARG_TOTAL_PAGES = "total_pages";

    public static OnboardingFragment newInstance(String title, String description, int imageResId, int pageNumber, int totalPages) {
        OnboardingFragment fragment = new OnboardingFragment();
        Bundle args = new Bundle();
        args.putString(ARG_TITLE, title);
        args.putString(ARG_DESCRIPTION, description);
        args.putInt(ARG_IMAGE, imageResId);
        args.putInt(ARG_PAGE, pageNumber);
        args.putInt(ARG_TOTAL_PAGES, totalPages);
        fragment.setArguments(args);
        return fragment;
    }


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_onboarding, container, false);

        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) TextView txtTitle = view.findViewById(R.id.txtTitle);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) TextView txtDescription = view.findViewById(R.id.txtDescription);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) ImageView imgOnboarding = view.findViewById(R.id.imgOnboarding);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) TextView txtPageNumber = view.findViewById(R.id.txtPageNumber);

        if (getArguments() != null) {
            txtTitle.setText(getArguments().getString(ARG_TITLE));
            txtDescription.setText(getArguments().getString(ARG_DESCRIPTION));
            imgOnboarding.setImageResource(getArguments().getInt(ARG_IMAGE));

            // ตั้งค่าหมายเลขหน้า เช่น "Page 1 of 3"
            int pageNumber = getArguments().getInt(ARG_PAGE);
            int totalPages = getArguments().getInt(ARG_TOTAL_PAGES);
            txtPageNumber.setText("Page " + pageNumber + " of " + totalPages);
        }

        return view;
    }
}
