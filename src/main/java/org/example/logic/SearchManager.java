package org.example.logic;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SearchManager {

    TrieThird trie;
    List<String> inputs;
    Result res;

    public SearchManager(Map<Integer, String> map, List<String> inputs){
        initTrie(map);
        this.inputs = inputs;
        res = new Result();
    }

    private void initTrie(Map<Integer, String> map){
        trie = new TrieThird();
        for (Integer key : map.keySet()){
            trie.newInsert(map.get(key), key);
        }
    }

    public Result commitSearch(){
        if(inputs.isEmpty())
        {
            return res;
        }
        for(String str : inputs){
            res.addResult(trie.getAllResults(str));
        }
        return res;
    }
}
