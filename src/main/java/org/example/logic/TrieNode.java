package org.example.logic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TrieNode {
    TrieNode[] children = new TrieNode[9000];
    boolean isWord;
    int[] ids = new int[4]; // dynamic array
    int idCount = 0;

    void addId(int id) {
        if (idCount == ids.length) {
            int[] newIds = new int[ids.length * 2];
            System.arraycopy(ids, 0, newIds, 0, ids.length);
            ids = newIds;
        }
        ids[idCount++] = id;
    }
}