package org.example.logic;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;

public class GsonCompiler {

    private final String pathToOutput;

    public GsonCompiler(String pathToOutput) {
        this.pathToOutput = pathToOutput;
    }

    public String turnResultToJson(Result res) {
        Gson gson = new Gson();
        return gson.toJson(res);
    }

    public void createAFile(Result result) {
        File file = new File(pathToOutput);
        try (PrintStream out = new PrintStream(new FileOutputStream(file))) {
            out.print(turnResultToJson(result));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
