package com.aligur.taboogame;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class GameState {

    public String teamAName;
    public String teamBName;
    public List<String> correctWords = new ArrayList<>();
    public List<String> tabooWords = new ArrayList<>();
    public List<String> passedWords = new ArrayList<>();
    public int teamAScore = 0;
    public int teamBScore = 0;
    public int turnNumber = 1;  // Optional: increase after each full cycle
    public int totalTurns = 3;     // Default = 3 total turns per team
    public int completedTurns = 0; // How many total turns have happened



    public String selectedCategory;
    public int roundTime;       // seconds
    public int penaltyPoints;   // negative score per taboo word
    public int passLimit;       // max passes per round

    public int currentTurn = 0; // 0 = Team A, 1 = Team B

    public Queue<Card> remainingCards = new LinkedList<>();

    public List<TurnStat> turnStats = new ArrayList<>();


    public void switchTurn() {
        currentTurn = (currentTurn == 0) ? 1 : 0;
    }
}
