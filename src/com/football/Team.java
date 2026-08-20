package com.football;

public class Team {
    private String name;
    private int score;
    public Team(String name){
        this.name=name;
        this.score=0;

    }

    public int getScore() {
        return score;
    }

    public String getName() {
        return name;
    }

    public void addGoal(){
        score++;
    }

    public void resetScore(){
        score=0;
    }

}
