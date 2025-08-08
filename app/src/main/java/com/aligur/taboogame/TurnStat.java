package com.aligur.taboogame;

import java.util.List;

public class TurnStat {
    public int teamIndex;  // 0 = Team A, 1 = Team B
    public List<String> correct;
    public List<String> taboo;
    public List<String> passed;

    public TurnStat(int teamIndex, List<String> correct, List<String> taboo, List<String> passed) {
        this.teamIndex = teamIndex;
        this.correct = correct;
        this.taboo = taboo;
        this.passed = passed;
    }
}
