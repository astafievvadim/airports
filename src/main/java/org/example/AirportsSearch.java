package org.example;

import org.example.logic.*;

import java.util.List;
import java.util.Map;

public class AirportsSearch {
    public static void main(String[] args) throws Exception {

        long initTime;

        String data = null, input = null, output = null;

        Map<Integer,String> map = null;
        List<String> list = null;

        DataReader dataReader = null;
        JsonCompiler jsn = null;
        InputReader inputReader = null;
        KMPSearchManager searchManager = null;

        int indexedColumnId = 1;

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "--data":
                    data = args[++i];
                    break;
                case "--indexed-column-id":
                    indexedColumnId = Integer.parseInt(args[++i]);
                    break;
                case "--input-file":
                    input = args[++i];
                    break;
                case "--output-file":
                    output = args[++i];
                    break;
            }
        }

        // testing:
        //data = "src/main/resources/airports.csv";
        //input = "src/main/resources/file.txt";
        //indexedColumnId = 2;
        //output = "src/main/resources/smth.json";


        if (data != null && input != null && output != null) {
            dataReader = new DataReader(data);
            jsn = new JsonCompiler(output);
            inputReader = new InputReader(input);

            map = dataReader.alternativeRead(indexedColumnId);
            list = inputReader.readInput();
            initTime = System.currentTimeMillis() ;
            searchManager = new KMPSearchManager(map,list);
        }
        else{
            return;
        }


        Result res = searchManager.commitSearch();
        res.setInitTime(initTime);

        jsn.createAFile(res);

        System.out.println(res);
    }
}
