package org.example.sports;

public class VolleyballPlayer extends Player {

    private int numberOfPoints;

    public VolleyballPlayer(String name, String team,
                            int position, int points) {
        super(name, "Volleyball", position, team);
        this.numberOfPoints = points;
    }

    @Override
    public String getInfo() {
        return super.getInfo() +
                ", Points: " + numberOfPoints;
    }
}


