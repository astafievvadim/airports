package org.example.logic;

import java.util.ArrayList;
import java.util.List;

public class TrieThird {

    TrieNode root = new TrieNode(' ');

    public TrieThird(){

    }

    public void newInsert(String word, int id) {

        String withoutQuotes = word. replaceAll("\"", "");
        TrieNode node = root;

        char[] chars = withoutQuotes.toCharArray();

            for(int i = 0; i < chars.length; i++){
            if(!node.children.containsKey(chars[i])){
                node.children.put(chars[i], new TrieNode(chars[i]));
            }
            node = node.children.get(chars[i]);
        }
        node.isWord = true;
        node.ids.add(id);
    }


    public SearchResult getAllResults(String prefix){

        List<Integer> list = new ArrayList<>();
        SearchResult sr = new SearchResult();
        sr.setSearch(prefix);
        TrieNode node = root;
        long temp = System.nanoTime() / 1000000;

        for (char ch : prefix.toCharArray()) {
            if (node.children.containsKey(ch))
                node = node.children.get(ch);
            else
                return sr;
        }

        additional(node, list,prefix);

        sr.setTime(System.nanoTime() / 1000000 - temp);

        sr.setResult(list);
        return sr;
    }

    private void additional(TrieNode node, List<Integer> list, String prefix){

        if(node.isWord){
            list.addAll(node.ids);
        }
        for (Character ch : node.children.keySet())
            additional(node.children.get(ch), list, (prefix + node.character));
    }
}