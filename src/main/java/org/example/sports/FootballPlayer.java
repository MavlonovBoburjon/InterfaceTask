package org.example.sports;

public class FootballPlayer extends Player {

    private int countOfRedCard;
    private int countOfYellowCard;
    private int countOfGoals;

    public FootballPlayer(String name, String team, int position,
                          int red, int yellow, int goals) {
        super(name, "Football", position, team);
        this.countOfRedCard = red;
        this.countOfYellowCard = yellow;
        this.countOfGoals = goals;
    }

    @Override
    public String getInfo() {
        return super.getInfo() +
                ", Red cards: " + countOfRedCard +
                ", Yellow cards: " + countOfYellowCard +
                ", Goals: " + countOfGoals;
    }
}


