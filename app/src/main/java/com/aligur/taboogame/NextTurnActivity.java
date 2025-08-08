package com.aligur.taboogame;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class NextTurnActivity extends AppCompatActivity {

    private GameState gameState;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_next_turn);

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setStatusBarColor(getResources().getColor(R.color.backgroundDark));
            getWindow().setNavigationBarColor(getResources().getColor(R.color.backgroundDark));
        }


        gameState = GameStateHolder.getInstance().getGameState();
        if (gameState == null) {
            finish();
            return;
        }

        TextView turnInfoText = findViewById(R.id.turnInfoText);
        TextView correctStat = findViewById(R.id.correctStat);
        TextView tabooStat = findViewById(R.id.tabooStat);
        TextView passStat = findViewById(R.id.passStat);
        LinearLayout wordOverviewContainer = findViewById(R.id.wordOverviewContainer);
        Button nextOrResultBtn = findViewById(R.id.nextOrResultBtn);

        String teamName = (gameState.currentTurn == 0) ? gameState.teamBName : gameState.teamAName;
        int displayTurn = (gameState.completedTurns + 1) / 2;
        turnInfoText.setText(teamName + " – Turn " + displayTurn);

        int turnScore = (gameState.currentTurn == 1)
                ? gameState.teamAScore
                : gameState.teamBScore;

        TextView teamAScoreLabel = findViewById(R.id.teamAScoreLabel);
        TextView teamBScoreLabel = findViewById(R.id.teamBScoreLabel);

        teamAScoreLabel.setText(gameState.teamAName + ": " + gameState.teamAScore);
        teamBScoreLabel.setText(gameState.teamBName + ": " + gameState.teamBScore);


        // Update counts
        List<String> correct = gameState.correctWords;
        List<String> taboo = gameState.tabooWords;
        List<String> passed = gameState.passedWords;

        correctStat.setText("✔ " + correct.size());
        tabooStat.setText("✘ " + taboo.size());
        passStat.setText("⏭ " + passed.size());

        // Show colored words (TODO: Replace hardcoded colors if needed)
        for (String word : correct) {
            wordOverviewContainer.addView(makeWordLabel(word, Color.parseColor("#4CAF50"))); // light green
        }
        for (String word : taboo) {
            wordOverviewContainer.addView(makeWordLabel(word, Color.parseColor("#F44336"))); // light red
        }
        for (String word : passed) {
            wordOverviewContainer.addView(makeWordLabel(word, Color.parseColor("#FF9800"))); // light blue
        }

        // Button behavior
        boolean gameOver = gameState.completedTurns >= gameState.totalTurns * 2;
        nextOrResultBtn.setText(gameOver ? "Show Results" : "Next Round");

        nextOrResultBtn.setOnClickListener(v -> {
            if (gameOver) {
                startActivity(new Intent(this, ResultActivity.class));
            } else {
                startActivity(new Intent(this, AnimationActivity.class));
            }
            finish();
        });
    }

    private TextView makeWordLabel(String text, int bgColor) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setTextColor(Color.BLACK);
        tv.setBackgroundColor(bgColor);
        tv.setPadding(16, 8, 16, 8);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.setMargins(8, 8, 8, 8);
        tv.setLayoutParams(lp);
        return tv;
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        // Do nothing or show a toast
        // Toast.makeText(this, "Back disabled", Toast.LENGTH_SHORT).show();
    }

}
