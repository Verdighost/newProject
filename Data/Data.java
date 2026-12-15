package Data;

public record Data(String firstName, String lastName, String date, int packNumber, int score) {
    public Data {
        firstName = firstName.trim();
        lastName = lastName.trim();
        date = date.trim();
    }
}