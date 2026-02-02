package org.example.sports;

public abstract class Player implements Information {

    private String nameOfPlayer;
    private String sportType;
    private int numberPosition;
    private String teamName;

    public Player(String nameOfPlayer, String sportType,
                  int numberPosition, String teamName) {
        this.nameOfPlayer = nameOfPlayer;
        this.sportType = sportType;
        this.numberPosition = numberPosition;
        this.teamName = teamName;
    }

    @Override
    public String getTeamName() {
        return teamName;
    }

    @Override
    public String getInfo() {
        return "Player: " + nameOfPlayer +
                ", Sport: " + sportType +
                ", Position: " + numberPosition +
                ", Team: " + getTeamName();
    }
}


