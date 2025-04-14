package org.example.logic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SearchResult {

    private String search; //for prefix
    private List<Integer> result = new ArrayList<>();
    private long time;

    public SearchResult(String search, List<Integer> result, long time) {
        this.search = search;
        this.result = result;
        this.time = time;
    }

    public SearchResult(){

    }

    @Override
    public String toString() {

        return search + " " + result + " " + time;
    }

    public String getSearch() {
        return search;
    }

    public void setSearch(String search) {
        this.search = search;
    }

    public List<Integer> getResult() {
        return result;
    }

    public void setResult(List<Integer> result) {
        Collections.sort(result);
        this.result = result;
    }

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }
}
