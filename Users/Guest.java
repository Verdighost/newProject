package Users;

public class Guest implements User{
    private String email;

    public Guest(String email) {
        this.email = email;
    }

    @Override
    public UserTypes getType() {
        return UserTypes.GUEST;
    }

    @Override
    public String getEmail() {
        return email;
    }
}
