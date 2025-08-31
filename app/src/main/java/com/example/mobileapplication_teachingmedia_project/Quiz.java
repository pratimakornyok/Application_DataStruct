package com.example.mobileapplication_teachingmedia_project;

public class Quiz {
    private String questionText;
    private String[] options;
    private int correctIndex;

    public Quiz(String questionText, String[] options, int correctIndex) {
        this.questionText = questionText;
        this.options = options;
        this.correctIndex = correctIndex;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String[] getOptions() {
        return options;
    }

    public int getCorrectIndex() {
        return correctIndex;
    }
}
