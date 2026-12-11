package Users;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;

public class UserHandler {
    private String filePath = "C:/Users/Hovan Y/SDLC/newProject/Users/Users.csv";
    private ArrayList<ArrayList<String>> CSV = new ArrayList<>();
    public UserHandler() {
        loadCSV();
    }

    private void loadCSV() {
        System.out.println("Hello?");
        try (BufferedReader br = Files.newBufferedReader(Paths.get(filePath))){
            String line;
            while ((line = br.readLine()) != null){
                String[] values = line.split(",");
                ArrayList<String> row = new ArrayList<>();
                for (String value: values) {
                    row.add(value);
                }
                CSV.add(row);
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
