package org.example.logic;

import java.util.*;

public class KMPSearchManager {
    private final Result res;

    public KMPSearchManager(Map<Integer, String> map, List<String> inputs) {
        this.res = new Result();

        if (inputs == null || inputs.isEmpty() || map == null || map.isEmpty()) {
            return;
        }

        List<SearchResult> results = new ArrayList<>();

        for (String prefix : inputs) {
            long start = System.nanoTime();

            List<Integer> matchedIds = new ArrayList<>();

            for (Map.Entry<Integer, String> entry : map.entrySet()) {
                String value = stripQuotes(entry.getValue());
                int id = entry.getKey();

                if (KMPVariant.isPrefix(value, prefix)) {
                    matchedIds.add(id);
                }
            }

            long duration = System.nanoTime() - start;

            if (!matchedIds.isEmpty()) {
                SearchResult match = new SearchResult();
                match.setTime(duration);
                match.setSearch(prefix);
                match.setResult(matchedIds);
                results.add(match);
            }
        }

        for (SearchResult sr : results) {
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
