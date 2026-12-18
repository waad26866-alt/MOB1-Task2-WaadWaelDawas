package com.example.affirmationsapp;

public class AffirmationItem {
    private final int imageResId;
    private final String quoteText;
    public AffirmationItem(int imageResId, String quoteText) {
        this.imageResId = imageResId;
        this.quoteText = quoteText;
    }
    public int getImageResId() {
        return imageResId;
    }
    public String getQuoteText() {
        return quoteText;
    }
}
