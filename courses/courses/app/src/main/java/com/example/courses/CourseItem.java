package com.example.courses;

public class CourseItem {
    private final int imageResId;
    private final String title;
    private final int lessonCount;
    public CourseItem(int imageResId, String title, int lessonCount) {
        this.imageResId = imageResId;
        this.title = title;
        this.lessonCount = lessonCount;
    }
    public int getImageResId() {
        return imageResId;
    }
    public String getTitle() {
        return title;
    }
    public int getLessonCount() {
        return lessonCount;
    }
}

