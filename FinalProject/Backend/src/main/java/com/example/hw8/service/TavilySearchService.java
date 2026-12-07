package com.example.hw8.service;

import com.example.hw8.model.WebPage;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class TavilySearchService {

    @Value("${tavily.enabled:false}")
    private boolean enabled;

    @Value("${tavily.apiKey:}")
    private String apiKey;

    private final RestTemplate restTemplate =
            new RestTemplate();

    public List<WebPage> searchPages(String query) {

        List<WebPage> results = new ArrayList<>();

        if (!enabled || apiKey.isBlank()) {
            return results;
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        Map<String, Object> body = new LinkedHashMap<>();

        body.put("query", query);
        body.put("max_results", 10);
        body.put("search_depth", "basic");

        HttpEntity<Map<String, Object>> request =
                new HttpEntity<>(body, headers);

        ResponseEntity<Map> response =
                restTemplate.postForEntity(
                        "https://api.tavily.com/search",
                        request,
                        Map.class
                );

        Map<?, ?> responseBody = response.getBody();

        if (responseBody == null) {
            return results;
        }

        Object itemsObject = responseBody.get("results");

        if (itemsObject instanceof List<?>) {

            List<?> items = (List<?>) itemsObject;

            int rank = 1;

            for (Object itemObject : items) {

                if (itemObject instanceof Map<?, ?>) {

                    Map<?, ?> item = (Map<?, ?>) itemObject;

                    String title = Objects.toString(
                            item.get("title"), "");

                    String url = Objects.toString(
                            item.get("url"), "");

                    String content = Objects.toString(
                            item.get("content"), "");

                    if (!title.isBlank() && !url.isBlank()) {

                        results.add(
                                new WebPage(
                                        title,
                                        url,
                                        content,
                                        rank
                                )
                        );
                    }
                }

                rank++;
            }
        }

        return results;
    }

    // 保留原本 HW8 的搜尋功能
    public Map<String, String> search(String query) {

        Map<String, String> results =
                new LinkedHashMap<>();

        for (WebPage page : searchPages(query)) {
            results.put(page.getTitle(), page.getUrl());
        }

        return results;
    }
}