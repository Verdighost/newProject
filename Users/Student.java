package Users;

public class Student implements User{
    private String email;
    private String password;

    public Student(String email, String password) {
        this.email = email;
        this.password = password;
    }

    @Override
    public UserTypes getType() {
        return UserTypes.STUDENT;
    }

    @Override
    public String getEmail() {
        return email;
    }

    @Override
    public String getPassword() {
        return password;
    }
}
