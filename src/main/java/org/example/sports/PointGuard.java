package org.example.sports;

public class PointGuard extends BasketballPlayer {

    private int countOfGuard;

    public PointGuard(String name, String team,
                      int position, int goals, int guard) {
        super(name, team, position, goals);
        this.countOfGuard = guard;
    }

    @Override
    public String getInfo() {
        return super.getInfo() +
                ", Guards: " + countOfGuard;
    }
}


