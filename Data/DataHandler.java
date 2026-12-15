package Data;

import java.util.ArrayList;

import CSV.CSVReader;

public class DataHandler {
    private final String filePath = "C:/Users/Hovan Y/SDLC/newProject/Data/Scores.csv";
    ArrayList<Data> data;
    
    public DataHandler() {
        CSVReader CSV = new CSVReader(filePath);
        
    }
}
