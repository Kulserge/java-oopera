package model.show;

import model.person.Actor;
import model.person.Choreographer;
import model.person.Director;
import model.person.MusicAuthor;

import java.util.ArrayList;

public class Ballet extends MusicalShow {
    private final Choreographer choreographer;

    public Ballet(String title, int duration, Director director, ArrayList<Actor> listOfActors, MusicAuthor musicAuthor, String librettoText, Choreographer choreographer) {
        super(title, duration, director, listOfActors, musicAuthor, librettoText);
        this.choreographer = choreographer;
    }
}
