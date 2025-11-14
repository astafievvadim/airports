package org.example.logic;

import java.util.ArrayList;
import java.util.List;

public class TrieThird {



    private final TrieNode root = new TrieNode();

    public void newInsert(String word, int id) {
        TrieNode node = root;
        char[] chars = stripQuotes(word);

        for (char c : chars) {
            if (node.children[c] == null) {
                node.children[c] = new TrieNode();
            }
            node = node.children[c];
        }

        node.isWord = true;
        node.addId(id);
    }

    public SearchResult getAllResults(String prefix) {
        List<Integer> list = new ArrayList<>();
        SearchResult sr = new SearchResult();
        sr.setSearch(prefix);

        TrieNode node = root;
        long temp = System.nanoTime() / 1_000_000;

        for (char ch : prefix.toCharArray()) {
            if (node.children[ch] == null) {
                sr.setTime(System.nanoTime() / 1_000_000 - temp);
                sr.setResult(list);
                return sr;
            }
            node = node.children[ch];
        }

        collectIds(node, list);
        sr.setTime(System.nanoTime() / 1_000_000 - temp);
        sr.setResult(list);
        return sr;
    }

    private void collectIds(TrieNode node, List<Integer> list) {
        if (node.isWord) {
            for (int i = 0; i < node.idCount; i++) {
                list.add(node.ids[i]);
            }
        }

        for (int i = 0; i < node.children.length; i++) {
            TrieNode child = node.children[i];
            if (child != null) {
                collectIds(child, list);
            }
        }
    }

    private char[] stripQuotes(String word) {
        int len = word.length();
        char[] temp = new char[len];
        int j = 0;

        for (int i = 0; i < len; i++) {
            char c = word.charAt(i);
            if (c != '"') {
                temp[j++] = c;
            }
        }

        char[] result = new char[j];
        System.arraycopy(temp, 0, result, 0, j);
        return result;
    }
}