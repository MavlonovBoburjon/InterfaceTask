package org.example.sports;

public class GoalKeeper extends FootballPlayer {

    private int countOfSaves;

    public GoalKeeper(String name, String team, int position,
                      int red, int yellow, int goals, int saves) {
        super(name, team, position, red, yellow, goals);
        this.countOfSaves = saves;
    }

    @Override
    public String getInfo() {
        return super.getInfo() +
                ", Saves: " + countOfSaves;
    }
}

