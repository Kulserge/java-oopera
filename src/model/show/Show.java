package model.show;

import model.person.Actor;
import model.person.Director;

import java.util.ArrayList;

public class Show {
    private final String title;
    private final int duration;
    private final Director director;
    private final ArrayList<Actor> listOfActors;

    public Show(String title, int duration, Director director, ArrayList<Actor> listOfActors) {
        this.title = title;
        this.duration = duration;
        this.director = director;
        this.listOfActors = listOfActors;
    }

    public String getTitle() {
        return title;
    }

    public void printDirectorInfo() {
        System.out.println(director);
    }

    public void printAllActors() {
        System.out.println("Список актёров:");
        for (Actor actor : listOfActors) {
            System.out.println(actor);
        }
    }

    public void addNewActor(Actor newActor) {
        for (Actor actor : listOfActors) {
            if (actor.equals(newActor)) {
                System.out.println("Актёр <" + newActor.getFullName() + "> в списке уже есть!");
                return;
            }
        }
        listOfActors.add(newActor);
        System.out.println("Актёр <" + newActor.getFullName() + "> в список добавлен");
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
