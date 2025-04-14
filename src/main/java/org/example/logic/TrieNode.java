package org.example.logic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TrieNode {

    Map<Character, TrieNode> children = new HashMap<Character, TrieNode>();
    TrieNode parent;
    char character;
    boolean isWord;
    List<Integer> ids = new ArrayList<>();

    public TrieNode(){
        children = new HashMap<Character, TrieNode>();
        isWord = false;
    }

    public Map<Character, TrieNode> getChildren() {
        return children;
    }

    public TrieNode(char character){
        this.character = character;
    }

}
