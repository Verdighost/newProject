package CSV;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class CSVReader {
    private final Path path;
    private ArrayList<ArrayList<String>> CSV;

    public CSVReader(String filePath) {
        this.path = Path.of(filePath);
        readFile();
    }

    public void readFile() {
        CSV = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(path)){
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

    public void writeFile() {
        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            for (ArrayList<String> row : CSV){
                writer.write(String.join(",",row));
                writer.newLine();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ArrayList<ArrayList<String>> getCSV(){
        return CSV;
    }

    public void setCSV(ArrayList<ArrayList<String>> newCSV) {
        CSV.clear();
        CSV.addAll(0, newCSV);
    }

    public void addToCSV(ArrayList<String> newRow){
        CSV.add(newRow);
    }
}
