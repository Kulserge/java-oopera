import java.util.ArrayList;

public class Show {
    private final String title;
    private int duration;
    private Director director;
    private ArrayList<Actor> listOfActors;

    public Show(String title, int duration, Director director, ArrayList<Actor> listOfActors) {
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = listOfActors;
    }

    public void printDirectorInfo() {
        String info = "Режиссёр: " + director.getName() + " " + director.getSurname();
        System.out.println(info);
    }

    public void printAllActors() {
        System.out.println("Список актёров:");
        for (Actor actor : listOfActors) {
            System.out.println(actor.getName() + " " + actor.getSurname() + " (" + actor.getHeight() + ")");
        }
    }

    public void addNewActor(Actor newActor) {
        String fullName = newActor.getName() + " " + newActor.getSurname();
        for (Actor actor : listOfActors) {
            if (actor.equals(newActor)) {
                System.out.println("Актёр <" + fullName + "> в списке уже есть!");
                return;
            }
        }
        listOfActors.add(newActor);
        System.out.println("Актёр <" + fullName + "> в список добавлен");
    }

    public void changeActor(Actor newActor, String targetSurname) {
        for (int i = 0; i < listOfActors.size(); i++) {
            String currentSurname = listOfActors.get(i).getSurname();
            if (currentSurname.equals(targetSurname)) {
                listOfActors.set(i, newActor);
                System.out.println("Актёр <" + targetSurname + "> заменён на <" + newActor.getSurname() + ">");
                return;
            }
        }
        System.out.println("Актёр с фамилией <" + targetSurname + "> отсутствует");
    }
}
