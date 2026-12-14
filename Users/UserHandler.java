package Users;

import java.util.ArrayList;

import CSV.CSVReader;

public class UserHandler {
    private String filePath = "C:/Users/Hovan Y/SDLC/newProject/Users/Users.csv";
    private CSVReader validUsers;
    private ArrayList<ArrayList<String>> users;

    public UserHandler() {
        validUsers = new CSVReader(filePath);
    }
    
    public boolean loginCheck(ArrayList<String> credentials){
        users = validUsers.getCSV();
        if (users.contains(credentials)){
            return true;
        } else {
            return false;
        }
    }
}
