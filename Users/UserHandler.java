package Users;

import java.util.ArrayList;

import CSV.CSVReader;

public class UserHandler {
    private String filePath = "C:/Users/Hovan Y/SDLC/newProject/Users/Users.csv";
    private ArrayList<User> users;

    public UserHandler() {
        CSVReader validUsers = new CSVReader(filePath);
        users = new ArrayList<>();
        setUsers(validUsers.getCSV());
    }
 
    public void setUsers(ArrayList<ArrayList<String>> CSV) {
        try {
            for(ArrayList<String> row : CSV) {
                String email = row.get(0);
                String password = row.get(1);
                String type = row.get(2);
                switch (type){
                    case "Type" -> {
                        System.out.println("Reading");
                    }
                    case "Coach" -> users.add(new Coach(email, password));
                    case "Student" -> users.add(new Student(email, password));
                    case "Guest" -> users.add(new Guest(email, password));
                    default -> {
                        System.out.println(type + " is an invalid type");
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean isValid(String username, String password){
        boolean isValid = false;
        for (User user: users){
            if (user.getEmail() == username && user.getPassword() == password) {
                isValid = true;
            }
        }
        return isValid;
    }
}