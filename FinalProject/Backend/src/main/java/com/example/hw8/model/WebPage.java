package com.example.hw8.model;

public class WebPage {

    private String title;
    private String url;
    private String content;
    private int originalRank;
    private int score;

    public WebPage(String title, String url,
                   String content, int originalRank) {
        this.title = title;
        this.url = url;
        this.content = content;
        this.originalRank = originalRank;
        this.score = 0;
    }

    public String getTitle() {
        return title;
    }

    public String getUrl() {
        return url;
    }

    public String getContent() {
        return content;
    }

    public int getOriginalRank() {
        return originalRank;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}