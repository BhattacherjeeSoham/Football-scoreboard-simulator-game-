package com.football;
public class Main {
    public static void main(String[] args) {
        Team teamA = new Team("Team A");
        Team teamB = new Team("Team B");
        Match match = new Match(teamA, teamB);
        new Scoreboard(match);
    }
}
