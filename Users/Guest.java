package Users;

public class Guest implements User{
    private String email;
    private String password;

    public Guest(String email, String password) {
        this.email = email;
        this.password = password;
    }

    @Override
    public UserTypes getType() {
        return UserTypes.GUEST;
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
