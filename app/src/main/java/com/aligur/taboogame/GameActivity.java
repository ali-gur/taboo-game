package com.aligur.taboogame;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.content.Context;
import android.os.VibrationEffect;
import android.os.Vibrator;


import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class GameActivity extends AppCompatActivity {

    private GameState gameState;
    private ArrayList<String> correctWords = new ArrayList<>();
    private ArrayList<String> tabooWords = new ArrayList<>();
    private ArrayList<String> passedWords = new ArrayList<>();

    private boolean isPaused = false;

    private TextView timerText, scoreText, turnIndicatorText;
    private Button correctBtn, tabooBtn, passBtn;
    private CountDownTimer timer;
    private int remainingTime;

    private int remainingPasses;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setStatusBarColor(getResources().getColor(R.color.backgroundDark));
            getWindow().setNavigationBarColor(getResources().getColor(R.color.backgroundDark));
        }


        gameState = GameStateHolder.getInstance().getGameState();
        if (gameState == null) {
            Log.e("GameActivity", "GameState is NULL, returning to Config.");
            finish();
            return;
        }

        timerText = findViewById(R.id.timerText);
        scoreText = findViewById(R.id.scoreText);
        turnIndicatorText = findViewById(R.id.turnIndicatorText);
        correctBtn = findViewById(R.id.correctBtn);
        tabooBtn = findViewById(R.id.tabooBtn);
        passBtn = findViewById(R.id.passBtn);
        ImageButton pauseBtn = findViewById(R.id.pauseButton);

        updateTurnInfo();
        updateScoreDisplay();
        setupButtonActions();

        remainingTime = gameState.roundTime;
        remainingPasses = gameState.passLimit;
        updatePassButton();

        startTimer();

        pauseBtn.setOnClickListener(v -> {
            if (!isPaused) {
                isPaused = true;
                timer.cancel(); // Pause the timer
                showPauseDialog();
                setButtonsEnabled(false); // Disable game actions
            }
        });

        TextView wordText = findViewById(R.id.wordText);
        TextView tabooText = findViewById(R.id.tabooText);
        loadNewCard(wordText, tabooText);

    }

    private void updatePassButton() {
        passBtn.setText("⏭ Pass (" + remainingPasses + ")");
        if (remainingPasses <= 0) {
            passBtn.setEnabled(false);
            passBtn.setAlpha(0.5f); // Make it look disabled
        } else {
            passBtn.setEnabled(true);
            passBtn.setAlpha(1.0f);
        }
    }


    private void loadNewCard(TextView wordText, TextView tabooText) {
        Card nextCard = gameState.remainingCards.poll();
        if (nextCard == null) {
            // Handle empty deck (shouldn't happen in normal play)
            wordText.setText("NO MORE CARDS");
            tabooText.setText("-");
            return;
        }

        wordText.setText(nextCard.getWord());
        tabooText.setText(String.join("\n\n", nextCard.getTabooWords()));
    }


    private void setButtonsEnabled(boolean enabled) {
        correctBtn.setEnabled(enabled);
        tabooBtn.setEnabled(enabled);
        passBtn.setEnabled(enabled);
    }

    private void showPauseDialog() {
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Game Paused")
                .setMessage("What do you want to do?")
                .setCancelable(false)
                .setPositiveButton("Resume", (dialog, which) -> {
                    isPaused = false;
                    startTimer(); // Restart timer
                    setButtonsEnabled(true); // Re-enable game buttons
                })
                .setNegativeButton("End Turn", (dialog, which) -> {
                    endRound(); // Finish the turn early
                })
                .show();
    }

    private void vibrateDevice() {
        Vibrator vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
        if (vibrator != null) {
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                vibrator.vibrate(VibrationEffect.createOneShot(300, VibrationEffect.DEFAULT_AMPLITUDE));
            } else {
                vibrator.vibrate(300); // deprecated for API < 26
            }
        }
    }




    private void updateTurnInfo() {
        String teamName = (gameState.currentTurn == 0) ? gameState.teamAName : gameState.teamBName;
        int turnDisplay = (gameState.completedTurns / 2) + 1;
        turnIndicatorText.setText(teamName + " – Turn " + turnDisplay);
    }

    private void updateScoreDisplay() {
        scoreText.setText("Score: " + (gameState.currentTurn == 0 ? gameState.teamAScore : gameState.teamBScore));
    }

    private void startTimer() {
        timer = new CountDownTimer(remainingTime * 1000L, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                remainingTime = (int) (millisUntilFinished / 1000);
                timerText.setText("Time: " + remainingTime);
            }

            @Override
            public void onFinish() {
                endRound();
            }
        }.start();
    }

    private void setupButtonActions() {
        correctBtn.setOnClickListener(v -> {
            if (gameState.currentTurn == 0) gameState.teamAScore++;
            else gameState.teamBScore++;
            updateScoreDisplay();
            correctWords.add(
                    ((TextView) findViewById(R.id.wordText)).getText().toString()
            );

            loadNewCard(findViewById(R.id.wordText), findViewById(R.id.tabooText));
        });

        tabooBtn.setOnClickListener(v -> {
            vibrateDevice(); // Vibrate on taboo word
            if (gameState.currentTurn == 0) gameState.teamAScore -= gameState.penaltyPoints;
            else gameState.teamBScore -= gameState.penaltyPoints;
            updateScoreDisplay();
            tabooWords.add(
                    ((TextView) findViewById(R.id.wordText)).getText().toString()
            );

            loadNewCard(findViewById(R.id.wordText), findViewById(R.id.tabooText));
        });

        passBtn.setOnClickListener(v -> {
            remainingPasses--;
            updatePassButton();
            passedWords.add(
                    ((TextView) findViewById(R.id.wordText)).getText().toString()
            );

            loadNewCard(findViewById(R.id.wordText), findViewById(R.id.tabooText));
        });

    }

    private void endRound() {
        gameState.completedTurns++;


        gameState.switchTurn();
        gameState.correctWords = correctWords;
        gameState.tabooWords = tabooWords;
        gameState.passedWords = passedWords;

        gameState.turnStats.add(new TurnStat(
                gameState.currentTurn,
                new ArrayList<>(gameState.correctWords),
                new ArrayList<>(gameState.tabooWords),
                new ArrayList<>(gameState.passedWords)
        ));
        Intent intent = new Intent(GameActivity.this, NextTurnActivity.class);
        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        if (timer != null) timer.cancel();
        super.onDestroy();
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        // Do nothing or show a toast
        // Toast.makeText(this, "Back disabled", Toast.LENGTH_SHORT).show();
    }

}
