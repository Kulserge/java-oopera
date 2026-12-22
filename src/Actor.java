import java.util.Objects;

public class Actor extends Person {
    private final int height;

    public Actor(String name, String surname, Gender gender, int height) {
        super(name, surname, gender);
        this.height = height;
    }

    public int getHeight() {
        return height;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Actor actor = (Actor) obj;
        return this.getName().equals(actor.getName()) &&
                this.getSurname().equals(actor.getSurname()) &&
                (this.height == actor.getHeight());
    }

    @Override
    public int hashCode() {
        int hash = 17;
        if (getName() != null) {
            hash = hash + getName().hashCode();
        }
        hash = hash * 31;

        if (getSurname() != null) {
            hash = hash + getSurname().hashCode();
        }
        return hash * 31 + height;
    }

    @Override
    public String toString() {
        return getName() + " " + getSurname() + " (рост " + height + " см)";
    }
}
