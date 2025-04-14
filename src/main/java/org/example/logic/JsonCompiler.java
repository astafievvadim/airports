package org.example.logic;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;

public class JsonCompiler {

    String pathToOutput;
    public JsonCompiler(String pathToOutput){
        this.pathToOutput = pathToOutput;
    }

    public JSONObject turnResultToJson(Result res){
        JSONObject jo = new JSONObject();
        JSONArray ja = new JSONArray();
        JSONObject tempObj = new JSONObject();
        jo.put("initTime", res.getInitTime());

        for(int i = 0; i < res.getResult().size(); i++){

            SearchResult tempResult = res.getResult().get(i);

            tempObj.put("search", tempResult.getSearch());
            tempObj.put("result", tempResult.getResult());
            tempObj.put("time", tempResult.getTime());

            ja.put(tempObj);
        }
        jo.put("result", ja);

        return(jo);
    }

    public void createAFile(Result result){
        File file = new File(pathToOutput);
        try (PrintStream out = new PrintStream(new FileOutputStream(file))) {
            out.print(turnResultToJson(result));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
