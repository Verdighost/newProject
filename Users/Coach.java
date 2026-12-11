package Users;

public class Coach implements User{
    private String email;

    public Coach(String email) {
        this.email = email;
    }

    @Override
    public UserTypes getType() {
        return UserTypes.COACH;
    }

    @Override
    public String getEmail() {
        return email;
    }
}
