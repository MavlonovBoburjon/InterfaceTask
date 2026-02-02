package org.example.sports;

public class Setter extends VolleyballPlayer {

    private int countOfSets;

    public Setter(String name, String team,
                  int position, int points, int sets) {
        super(name, team, position, points);
        this.countOfSets = sets;
    }

    @Override
    public String getInfo() {
        return super.getInfo() +
                ", Sets: " + countOfSets;
    }
}


