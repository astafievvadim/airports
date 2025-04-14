package org.example.logic;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class DataReader {

    private String pathToFile;

    public DataReader(String pathToFile){
        this.pathToFile = pathToFile;
    }

    public Map<Integer,String> alternativeRead(int column) throws IOException {

        Map<Integer,String> temp = new HashMap<>();
        File file = new File(pathToFile);

        BufferedReader br = new BufferedReader(new FileReader(file));

        String line;
        while ((line = br.readLine()) != null) {
            String[] values = parseCsvLine(line);
            if (values.length >= 2 && !values[column-1].isEmpty()) {
                temp.put(Integer.parseInt(values[0]),values[column-1]);
            }

        }
        return temp;
    }
    private static String[] parseCsvLine(String line) {
        StringBuilder sb = new StringBuilder();
        boolean insideQuotes = false;
        for (char c : line.toCharArray()) {
            if (c == '"') {
                insideQuotes = !insideQuotes;
            }
            if (c == ',' && !insideQuotes) {
                sb.append('\n');
            } else {
                sb.append(c);
            }
        }
        return sb.toString().split("\n");
    }
}
