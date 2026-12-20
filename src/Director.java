import java.util.ArrayList;

public class Director {
    private final String name;
    private final String surname;
    private final Gender gender;
    private int numberOfShows;

    public Director(String name, String surname, Gender gender) {
        this.name = name;
        this.surname = surname;
        this.gender = gender;
    }
}
