package org.example;

import org.example.sports.*;
import org.example.converter.*;

public class Main {
    public static void main(String[] args) {
        FootballPlayer messi =
                new FootballPlayer("Messi", "PSG", 10, 1, 2, 30);

        GoalKeeper neuer =
                new GoalKeeper("Neuer", "Bayern", 1, 0, 1, 0, 50);

        Setter setter =
                new Setter("Ivan", "Zenit", 5, 120, 40);

        PointGuard pg =
                new PointGuard("Curry", "Warriors", 30, 200, 70);

        System.out.println(messi.getInfo());
        System.out.println(neuer.getInfo());
        System.out.println(setter.getInfo());
        System.out.println(pg.getInfo());

        System.out.println("\n--- TEMPERATURE ---");
        BaseConverter converter = new BaseConverter();

        double c = 25;
        System.out.println("C → K: " + converter.celsiusToKelvin(c));
        System.out.println("C → F: " + converter.celsiusToFahrenheit(c));
    }
}
