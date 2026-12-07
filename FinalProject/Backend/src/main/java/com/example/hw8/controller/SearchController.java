package com.example.hw8.controller;

import com.example.hw8.model.WebPage;
import com.example.hw8.model.Website;
import com.example.hw8.service.TavilySearchService;
import com.example.hw8.service.RankingService;
import com.example.hw8.service.RelatedKeywordService;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
public class SearchController {

    private final TavilySearchService searchService;
    private final RankingService rankingService;
    private final RelatedKeywordService keywordService;

    public SearchController(
            TavilySearchService searchService,
            RankingService rankingService,
            RelatedKeywordService keywordService) {

        this.searchService = searchService;
        this.rankingService = rankingService;
        this.keywordService = keywordService;
    }

    // 保留原本 HW8 的搜尋介面
    @GetMapping("/api/search")
    public Map<String, String> search(
            @RequestParam("query") String query) {

        return searchService.search(query);
    }

    // 期末專案搜尋介面
    @GetMapping("/api/recipes")
    public Map<String, Object> searchRecipes(
            @RequestParam("query") String query) {

        // Step 1: Search
        List<WebPage> originalPages =
                searchService.searchPages(query + " recipe");

        // Step 2: Webpage Ranking
        List<WebPage> rankedPages =
                rankingService.rankPages(
                        new ArrayList<>(originalPages), query);

        // Step 3: Website Ranking
        List<Website> rankedWebsites =
                rankingService.rankWebsites(rankedPages);

        // Step 4: Related Keywords
        Map<String, Integer> relatedKeywords =
                keywordService.getRelatedKeywords(
                        rankedWebsites, query);

        // Return results
        Map<String, Object> result = new LinkedHashMap<>();

        result.put("query", query);
        result.put("totalPages", rankedPages.size());
        result.put("totalWebsites", rankedWebsites.size());
        result.put("originalPages", originalPages);
        result.put("rankedPages", rankedPages);
        result.put("rankedWebsites", rankedWebsites);
        result.put("relatedKeywords", relatedKeywords);

        return result;
    }
}