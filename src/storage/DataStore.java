package storage;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.MappingIterator;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.RuntimeJsonMappingException;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.node.ArrayNode;

//import model.Team;
public class DataStore {
    public static List<List<Integer>> getTeamData(String path, int teamNum) throws StreamReadException, DatabindException, IOException{
        ObjectMapper mapper = new ObjectMapper();
        boolean foundCorruptData = false;
        try (Reader reader = Files.newBufferedReader(Paths.get(path));
             MappingIterator<List<List<Integer>>> iterator = mapper.readerFor(new TypeReference<List<List<Integer>>>() {}).readValues(reader);){
            List<List<Integer>> data;
            while(iterator.hasNext()){
                try {
                    List<List<Integer>> currentList = iterator.next();
                    if(currentList.get(0).get(0) == teamNum){
                        data = currentList;
                        return data;
                }
                } catch (ClassCastException | RuntimeJsonMappingException e) {
                    foundCorruptData = true;
                    break;
                }
            }
        }
        if(foundCorruptData){
            //Erase bad data?
            System.exit(1);
        }
        return null;
    }

    public static void saveTeamData(ArrayList<ArrayList<Integer>> data, String file) throws IOException{
        ObjectMapper mapper = new ObjectMapper();
        ArrayNode arraynode = (ArrayNode) mapper.readTree(file);
        arraynode.addPOJO(data);
        mapper.writeValue(new File(file), data);
    }

    public static void createFile(String fileName, String type){
        if(type.toLowerCase() == "json"){
            if(fileName.contains(".json")){
            File file = new File(fileName);
        } else {
            File file = new File(fileName + ".json");
        }
        } else if(type.toLowerCase() == "text" || type.toLowerCase() == "txt"){
            if(fileName.contains(".txt")){
                File file = new File(fileName);
            } else {
                File file = new File(fileName + ".txt");
            }
        }
        
        
        
    }
}
