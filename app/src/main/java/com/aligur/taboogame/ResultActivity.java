package com.aligur.taboogame;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    TextView winnerText, scoreText;

    TextView teamAStatsHeader, teamBStatsHeader;
    TextView teamACorrect, teamATaboo, teamAPass;
    TextView teamBCorrect, teamBTaboo, teamBPass;
    Button restartBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setStatusBarColor(getResources().getColor(R.color.backgroundDark));
            getWindow().setNavigationBarColor(getResources().getColor(R.color.backgroundDark));
        }

        // Bind Views
        winnerText = findViewById(R.id.winnerText);
        scoreText = findViewById(R.id.scoreText);
        teamAStatsHeader = findViewById(R.id.teamAStatsHeader);
        teamBStatsHeader = findViewById(R.id.teamBStatsHeader);
        teamACorrect = findViewById(R.id.teamACorrect);
        teamATaboo = findViewById(R.id.teamATaboo);
        teamAPass = findViewById(R.id.teamAPass);
        teamBCorrect = findViewById(R.id.teamBCorrect);
        teamBTaboo = findViewById(R.id.teamBTaboo);
        teamBPass = findViewById(R.id.teamBPass);
        restartBtn = findViewById(R.id.restartGameButton);

        GameState gameState = GameStateHolder.getInstance().getGameState();
        if (gameState == null) {
            finish();
            return;
        }

        // Set winner
        if (gameState.teamAScore > gameState.teamBScore) {
            winnerText.setText("Winner: " + gameState.teamAName);
        } else if (gameState.teamBScore > gameState.teamAScore) {
            winnerText.setText("Winner: " + gameState.teamBName);
        } else {
            winnerText.setText("It’s a tie!");
        }

        // Show total scores
        scoreText.setText(gameState.teamAName + ": " + gameState.teamAScore + "   "
                + gameState.teamBName + ": " + gameState.teamBScore);

        teamAStatsHeader.setText("Stats – " + gameState.teamAName);
        teamBStatsHeader.setText("Stats – " + gameState.teamBName);


        // Track total stats
        int aCorrect = 0, aTaboo = 0, aPass = 0;
        int bCorrect = 0, bTaboo = 0, bPass = 0;

        for (TurnStat turn : gameState.turnStats) {
            if (turn.teamIndex == 1) {
                aCorrect += turn.correct.size();
                aTaboo += turn.taboo.size();
                aPass += turn.passed.size();
            } else {
                bCorrect += turn.correct.size();
                bTaboo += turn.taboo.size();
                bPass += turn.passed.size();
            }
        }

        // Set stats for Team A
        teamACorrect.setText("✔ " + aCorrect);
        teamATaboo.setText("✘ " + aTaboo);
        teamAPass.setText("⏭ " + aPass);

        // Set stats for Team B
        teamBCorrect.setText("✔ " + bCorrect);
        teamBTaboo.setText("✘ " + bTaboo);
        teamBPass.setText("⏭ " + bPass);

        // Restart
        restartBtn.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        // Do nothing or show a toast
        // Toast.makeText(this, "Back disabled", Toast.LENGTH_SHORT).show();
    }

}
