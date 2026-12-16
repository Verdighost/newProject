package CSV;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class CSVReader {
    private final Path path;
    private final ArrayList<ArrayList<String>> CSV;

    public CSVReader(String filePath) {
        this.path = Path.of(filePath);
        this.CSV = readFile();
    }

    public ArrayList<ArrayList<String>> readFile() {
        try (BufferedReader br = Files.newBufferedReader(path)) {
            ArrayList<ArrayList<String>> CSV = new ArrayList<>();
            String line;
            while ((line = br.readLine()) != null){
                String[] values = line.split(",");
                ArrayList<String> row = new ArrayList<>();
                for (String value: values) {
                    row.add(value);
                }
                CSV.add(row);
            }
            return CSV;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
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

    public ArrayList<ArrayList<String>> getCSV() {
        return CSV;
    }

    public ArrayList<String> getRow(int index) {
        return CSV.get(index);
    }

    public String getValue(int indexX, int indexY){
        return getRow(indexX).get(indexY);
    }

    public void add(ArrayList<String> row) {
        CSV.add(row);
    }
}
