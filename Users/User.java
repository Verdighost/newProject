package Users;

public interface User {
    enum UserTypes {
        STUDENT,
        COACH,
        GUEST
    }

    default UserTypes getType() {
        return UserTypes.GUEST;
    }

    default String getEmail() {
        return "";
    }

    default String getPassword(){
        return "";
    }

}