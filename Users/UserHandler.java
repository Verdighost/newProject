package Users;

import java.util.ArrayList;

import CSV.CSVReader;

public class UserHandler {
    private String filePath = "C:/Users/Hovan Y/SDLC/newProject/Users/Users.csv";
    private CSVReader validUsers;
    private ArrayList<ArrayList<String>> CSV;
    private ArrayList<User> users;

    public UserHandler() {
        validUsers = new CSVReader(filePath);
        CSV = validUsers.getCSV();
        for(ArrayList<String> row : CSV) {
            
        }
    }
    
}
