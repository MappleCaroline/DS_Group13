package com.example.hw8.service;

import com.example.hw8.model.WebPage;
import com.example.hw8.model.Website;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RelatedKeywordService {

    private static final Set<String> STOP_WORDS = Set.of(
            "the", "a", "an", "and", "or", "to",
            "of", "in", "is", "for", "with", "on",
            "this", "that", "you", "your", "it",
            "are", "be", "as", "from", "at", "by",
            "recipe", "recipes", "how", "can",
            "make", "add", "into", "then"
    );

    public Map<String, Integer> getRelatedKeywords(
            List<Website> websites, String query) {

        Map<String, Integer> frequency = new HashMap<>();

        Set<String> inputKeywords = new HashSet<>(
                Arrays.asList(
                        query.toLowerCase(Locale.ROOT)
                                .split("[,，\\s]+")
                )
        );

        int limit = Math.min(3, websites.size());

        for (int i = 0; i < limit; i++) {

            Website website = websites.get(i);

            for (WebPage page : website.getPages()) {

                if (page.getScore() == 0) {
                    continue;
                }

                String text = (page.getTitle() + " "
                        + page.getContent())
                        .toLowerCase(Locale.ROOT);

                String[] words = text.split("[^a-z]+");

                Set<String> uniqueWords = new HashSet<>();

                for (String word : words) {

                    if (word.length() < 3
                            || STOP_WORDS.contains(word)
                            || inputKeywords.contains(word)) {
                        continue;
                    }

                    uniqueWords.add(word);
                }

                for (String word : uniqueWords) {
                    frequency.merge(word, 1, Integer::sum);
                }
            }
        }

        Map<String, Integer> result = new LinkedHashMap<>();

        frequency.entrySet().stream()
                .sorted(
                        Map.Entry
                                .<String, Integer>comparingByValue()
                                .reversed()
                                .thenComparing(Map.Entry.comparingByKey())
                )
                .limit(10)
                .forEach(entry ->
                        result.put(entry.getKey(), entry.getValue())
                );

        return result;
    }
}