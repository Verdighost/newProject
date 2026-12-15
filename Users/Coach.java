package Users;

public class Coach implements User{
    private String email;
    private String password;

    public Coach(String email, String password) {
        this.email = email;
        this.password = password;
    }

    @Override
    public UserTypes getType() {
        return UserTypes.COACH;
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
