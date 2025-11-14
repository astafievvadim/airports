package org.example.logic;

import java.util.*;

public class KMPSearchManager {
    private final Result res;

    public KMPSearchManager(Map<Integer, String> map, List<String> inputs) {
        this.res = new Result();

        if (inputs == null || inputs.isEmpty() || map == null || map.isEmpty()) {
            return;
        }

        List<SearchResult> groupedResults = new ArrayList<>();

        for (String prefix : inputs) {
            long start = System.nanoTime();  // Start timer for this prefix

            List<Integer> matchedIds = new ArrayList<>();

            for (Map.Entry<Integer, String> entry : map.entrySet()) {
                String value = stripQuotes(entry.getValue());
                int id = entry.getKey();

                if (KMPVariant.isPrefix(value, prefix)) {
                    matchedIds.add(id);
                }
            }

            long duration = System.nanoTime() - start;  // Duration for this search

            if (!matchedIds.isEmpty()) {
                SearchResult match = new SearchResult();
                match.setTime(duration); // Time spent for this prefix search in nanoseconds
                match.setSearch(prefix);
                match.setResult(matchedIds);
                groupedResults.add(match);
            }
        }

        for (SearchResult sr : groupedResults) {
            res.addResult(sr);
        }
    }

    public Result commitSearch() {
        return res;
    }

    private String stripQuotes(String word) {
        if (word == null || word.indexOf('"') == -1) return word;
        StringBuilder sb = new StringBuilder(word.length());
        for (char c : word.toCharArray()) {
            if (c != '"') sb.append(c);
        }
        return sb.toString();
    }
}
