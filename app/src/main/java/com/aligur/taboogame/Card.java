package com.aligur.taboogame;

import java.util.List;

public class Card {
    private String word;
    private List<String> tabooWords;

    public Card(String word, List<String> tabooWords) {
        this.word = word;
        this.tabooWords = tabooWords;
    }

    public String getWord() {
        return word;
    }

    public List<String> getTabooWords() {
        return tabooWords;
    }
}
