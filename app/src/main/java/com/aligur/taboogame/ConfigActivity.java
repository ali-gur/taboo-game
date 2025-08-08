package com.aligur.taboogame;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.Console;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class ConfigActivity extends AppCompatActivity {

    EditText teamAInput, teamBInput;
    Spinner categorySpinner;
    SeekBar timeSeekBar, passSeekBar, penaltySeekBar, turnSeekBar;
    TextView timeValue, passValue, penaltyValue, turnValue;
    Button startGameBtn;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_config);

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setStatusBarColor(getResources().getColor(R.color.backgroundDark));
            getWindow().setNavigationBarColor(getResources().getColor(R.color.backgroundDark));
        }


        // Bind UI
        teamAInput = findViewById(R.id.teamAInput);
        teamBInput = findViewById(R.id.teamBInput);
        categorySpinner = findViewById(R.id.categorySpinner);
        penaltySeekBar = findViewById(R.id.penaltySeekBar);
        penaltyValue = findViewById(R.id.penaltyValue);
        turnSeekBar = findViewById(R.id.turnSeekBar);
        turnValue = findViewById(R.id.turnValue);
        timeSeekBar = findViewById(R.id.timeSeekBar);
        timeValue = findViewById(R.id.timeValue);
        passSeekBar = findViewById(R.id.passSeekBar);
        passValue = findViewById(R.id.passValue);
        startGameBtn = findViewById(R.id.startGameButton);

        // Load dynamic categories
        ArrayList<String> categories = extractCategoriesFromCardsJson();
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                R.layout.spinner_item, // custom layout with text color
                categories
        );
        adapter.setDropDownViewResource(R.layout.spinner_item);

        categorySpinner.setAdapter(adapter);
        // Round Time (60–120)
        timeSeekBar.setMax(60);
        timeSeekBar.setProgress(30);
        timeValue.setText("Selected: 90");
        timeSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                int displayTime = 60 + progress;
                timeValue.setText("Selected: " + displayTime);
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // Pass Limit (0–5)
        passSeekBar.setMax(5);
        passSeekBar.setProgress(2);
        passValue.setText("Selected: 2");
        passSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                passValue.setText("Selected: " + progress);
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // Penalty Points (1–5)
        penaltySeekBar.setMax(4);
        penaltySeekBar.setProgress(0);
        penaltyValue.setText("Selected: 1");
        penaltySeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                int actual = progress + 1;
                penaltyValue.setText("Selected: " + actual);
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // Number of Turns (1–5)
        turnSeekBar.setMax(4);
        turnSeekBar.setProgress(2);
        turnValue.setText("Selected: 3");
        turnSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                int actual = progress + 1;
                turnValue.setText("Selected: " + actual);
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        findViewById(R.id.configRootLayout).setOnTouchListener((v, event) -> {
            hideKeyboard();
            return false;
        });

        startGameBtn.setOnClickListener(v -> {
            GameState gameState = new GameState();

            String teamA = teamAInput.getText().toString().trim();
            String teamB = teamBInput.getText().toString().trim();
            if (teamA.isEmpty()) teamA = "Team A";
            if (teamB.isEmpty()) teamB = "Team B";

            gameState.teamAName = teamA;
            gameState.teamBName = teamB;
            gameState.selectedCategory = categorySpinner.getSelectedItem().toString();
            gameState.roundTime = 60 + timeSeekBar.getProgress();
            gameState.passLimit = passSeekBar.getProgress();
            gameState.penaltyPoints = penaltySeekBar.getProgress() + 1;
            gameState.totalTurns = turnSeekBar.getProgress() + 1;

            // ✅ Shuffle before assigning to remainingCards
            ArrayList<Card> loadedCards = new ArrayList<>(CardLoader.loadCards(this, gameState.selectedCategory));
            java.util.Collections.shuffle(loadedCards);
            gameState.remainingCards.addAll(loadedCards);

            GameStateHolder.getInstance().setGameState(gameState);
            startActivity(new Intent(ConfigActivity.this, AnimationActivity.class));
        });
    }

    private void hideKeyboard() {
        View view = this.getCurrentFocus();
        if (view != null) {
            InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
            view.clearFocus();
        }
    }

    private ArrayList<String> extractCategoriesFromCardsJson() {
        ArrayList<String> categories = new ArrayList<>();
        try {
            InputStream is = getAssets().open("card_data.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();

            String json = new String(buffer, StandardCharsets.UTF_8);
            JSONObject root = new JSONObject(json);
            JSONArray names = root.names();
            for (int i = 0; i < names.length(); i++) {
                categories.add(names.getString(i));
            }
        } catch (Exception e) {
            e.printStackTrace();
            categories.add("classic");
        }
        return categories;
    }

}
