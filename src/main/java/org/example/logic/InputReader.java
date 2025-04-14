package org.example.logic;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InputReader {

    private String pathToFile;

    public InputReader(String pathToFile){
        this.pathToFile = pathToFile;
    }

    public List<String> readInput() throws IOException {

        List<String> list = new ArrayList<>();

        File file = new File(pathToFile);
        BufferedReader br = new BufferedReader(new FileReader(file));

        String line;

        while ((line = br.readLine()) != null) {
            list.add(line);
        }
        return list;
    }
}
