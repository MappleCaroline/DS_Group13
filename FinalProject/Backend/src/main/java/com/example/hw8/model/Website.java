package com.example.hw8.model;

import java.util.ArrayList;
import java.util.List;

public class Website {

    private String domain;
    private List<WebPage> pages;
    private int totalScore;

    public Website(String domain) {
        this.domain = domain;
        this.pages = new ArrayList<>();
        this.totalScore = 0;
    }

    public void addPage(WebPage page) {
        pages.add(page);
        totalScore += page.getScore();
    }

    public String getDomain() {
        return domain;
    }

    public List<WebPage> getPages() {
        return pages;
    }

    public int getTotalScore() {
        return totalScore;
    }
}