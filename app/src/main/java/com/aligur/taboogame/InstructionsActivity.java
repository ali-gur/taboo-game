package com.aligur.taboogame;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class InstructionsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_instructions);

        TextView instructionsText = findViewById(R.id.instructionsText);

        // Enable action bar back button
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Instructions");
        }

        String howToPlay = "\uD83D\uDCAC How to Play Taboo:\n\n" +
                "1. One player explains the main word on the card to their teammates.\n" +
                "2. But they CANNOT use the taboo words listed below the main word.\n" +
                "3. Teammates try to guess the word before time runs out.\n" +
                "4.\n" +
                "    - Tap \"Correct\" ➜ +1 point.\n" +
                "    - Tap \"Taboo\" ➜ Penalty (customizable).\n" +
                "    - Tap \"Pass\" ➜ Skip the word (limited).\n\n" +
                "\uD83D\uDD50 You play in turns. Each team plays a number of rounds.\n" +
                "\uD83C\uDFC6 The team with the highest score wins!";

        instructionsText.setText(howToPlay);
    }
}
