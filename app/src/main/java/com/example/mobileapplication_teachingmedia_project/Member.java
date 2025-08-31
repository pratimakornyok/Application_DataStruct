package com.example.mobileapplication_teachingmedia_project;

public class Member {
    private final String name;
    private final int imageResId;

    public Member(String name, int imageResId) {
        this.name = name;
        this.imageResId = imageResId;
    }

    public String getName() {
        return name;
    }

    public int getImageResId() {
        return imageResId;
    }
}