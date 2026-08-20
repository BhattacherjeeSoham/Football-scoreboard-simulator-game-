package com.football;

public class Match {
    private Team teamA;
    private Team teamB;
    public Team getTeamA() {
        return teamA;
    }

    public Team getTeamB() {
        return teamB;
    }

    public Match(Team teamA, Team teamB) {
        this.teamA = teamA;
        this.teamB = teamB;
    }

    public void goalTeamA() {
        teamA.addGoal();
    }

    public void goalTeamB() {
        teamB.addGoal();
    }

    public void resetMatch() {
        teamA.resetScore();
        teamB.resetScore();
    }

    public String getScore() {
        return teamA.getName() + " " + teamA.getScore() + " - " + teamB.getScore() + " " + teamB.getName();
    }
}
