package Users;

public class Student implements User{
    private String email;

    public Student(String email) {
        this.email = email;
    }

    @Override
    public UserTypes getType() {
        return UserTypes.STUDENT;
    }

    @Override
    public String getEmail() {
        return email;
    }
}
