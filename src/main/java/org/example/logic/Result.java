package org.example.logic;

/*
{“initTime”:100, “result”:[
{“search”: ”Bower”, “result”: [1, 2], “time”: 10},
{“search”: ”Asa”, “result”: [8, 4], “time”: 10},
{“search”: ”Ret”, “result”: [5, 100], “time”: 10}
]}
 */


import java.util.ArrayList;
import java.util.List;

public class Result {

    long initTime;
    List<SearchResult> result;

    public Result(long initTime, List<SearchResult> result) {
        this.initTime = initTime;
        this.result = result;
    }

    public void addResult(SearchResult sr){
        result.add(sr);
    }

    public Result() {
        result = new ArrayList<>();
    }


    @Override
    public String toString() {
        return initTime + " " + result;
    }

    public long getInitTime() {
        return initTime;
    }

    public void setInitTime(long initTime) {
        this.initTime = initTime;
    }

    public List<SearchResult> getResult() {
        return result;
    }

    public void setResult(List<SearchResult> result) {
        this.result = result;
    }
}
