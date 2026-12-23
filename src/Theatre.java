import model.person.*;
import model.show.Ballet;
import model.show.Opera;
import model.show.Show;

import java.util.ArrayList;

public class Theatre {
    public static void main(String[] args) {
        // 1. Создаём 3 актёров, 2 режиссеров, автора музыки и хореографа:
        Actor actor1 = new Actor("Сергей", "Куликов", Gender.MALE, 180);
        Actor actor2 = new Actor("Виктория", "Людская", Gender.FEMALE, 160);
        Actor actor3 = new Actor("Артём", "Людской", Gender.MALE, 110);
        Director director1 = new Director("Анна", "Агеева", Gender.FEMALE, 20);
        Director director2 = new Director("Мария", "Помазуева", Gender.FEMALE, 11);
        MusicAuthor musicAuthor = new MusicAuthor("Алексей", "Пузанов", Gender.MALE);
        Choreographer choreographer = new Choreographer("Юлия", "Митина", Gender.FEMALE);

        // 2. Создаём 3 спектакля: обычный, оперный и балет
        Show show = new Show("Вишнёвый сад", 140, director1, new ArrayList<>());
        Opera opera = new Opera("Почтальон из Лонжюмо", 120, director2, new ArrayList<>(), musicAuthor, "Либретто Почтальона из Лонжюмо", 9);
        Ballet ballet = new Ballet("Щелкунчик. Несказка", 130, director1, new ArrayList<>(), musicAuthor, "Либретто Щелкунчика. Несказка", choreographer);

        // 3. Распределяем актёров по спектаклям
        show.addNewActor(actor1);
        show.addNewActor(actor2);
        show.addNewActor(actor3);

        opera.addNewActor(actor2);
        opera.addNewActor(actor3);

        ballet.addNewActor(actor1);
        ballet.addNewActor(actor2);

        // 4. Выводим список актёров на экран
        System.out.println("\n" + show.getTitle());
        show.printAllActors();

        System.out.println("\n" + opera.getTitle());
        opera.printAllActors();

        System.out.println("\n" + ballet.getTitle());
        ballet.printAllActors();

        // 5. Заменим актёра в балете:
        System.out.println("\n" + ballet.getTitle());
        ballet.changeActor(actor3, "Куликов");
        ballet.printAllActors();

        // 6. Замена актёра на несуществующего:
        System.out.println("\n" + show.getTitle());
        ballet.changeActor(actor1, "Рожков");

        // 7. Выводим текст либретто для оперы и баллета:
        System.out.println();
        System.out.println(opera.getLibrettoText());
        System.out.println(ballet.getLibrettoText());
    }
}
