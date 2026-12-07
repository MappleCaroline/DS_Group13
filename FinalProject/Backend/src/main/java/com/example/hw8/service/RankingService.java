package com.example.hw8.service;

import com.example.hw8.model.WebPage;
import com.example.hw8.model.Website;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.util.*;

@Service
public class RankingService {

    // Webpage Ranking
    public List<WebPage> rankPages(
            List<WebPage> pages, String query) {

        Set<String> keywords = new HashSet<>(
                Arrays.asList(
                        query.toLowerCase(Locale.ROOT)
                                .split("[,，\\s]+")
                )
        );

        keywords.remove("");

        for (WebPage page : pages) {

            String text = (page.getTitle() + " "
                    + page.getContent())
                    .toLowerCase(Locale.ROOT);

            int score = 0;

            for (String keyword : keywords) {
                if (text.contains(keyword)) {
                    score++;
                }
            }

            page.setScore(score);
        }

        pages.sort(
                Comparator.comparingInt(WebPage::getScore)
                        .reversed()
                        .thenComparingInt(WebPage::getOriginalRank)
        );

        return pages;
    }

    // Website Ranking
    public List<Website> rankWebsites(List<WebPage> pages) {

        Map<String, Website> websiteMap = new HashMap<>();

        for (WebPage page : pages) {

            String domain = getDomain(page.getUrl());

            if (!websiteMap.containsKey(domain)) {
                websiteMap.put(domain, new Website(domain));
            }

            websiteMap.get(domain).addPage(page);
        }

        PriorityQueue<Website> queue = new PriorityQueue<>(
                Comparator.comparingInt(Website::getTotalScore)
                        .reversed()
                        .thenComparing(Website::getDomain)
        );

        queue.addAll(websiteMap.values());

        List<Website> rankedWebsites = new ArrayList<>();

        while (!queue.isEmpty()) {
            rankedWebsites.add(queue.poll());
        }

        return rankedWebsites;
    }

    private String getDomain(String url) {

        try {
            String host = URI.create(url).getHost();

            if (host == null) {
                return url;
            }

            return host.toLowerCase(Locale.ROOT)
                    .replaceFirst("^www\\.", "");

        } catch (Exception e) {
            return url;
        }
    }
}