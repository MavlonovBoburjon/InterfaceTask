package org.example.sports;

public class BasketballPlayer extends Player {

    private int numberOfGoals;

    public BasketballPlayer(String name, String team,
                            int position, int goals) {
        super(name, "Basketball", position, team);
        this.numberOfGoals = goals;
    }

    @Override
    public String getInfo() {
        return super.getInfo() +
                ", Goals: " + numberOfGoals;
    }
}

