package com.aligur.taboogame;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button startButton, instructionsButton;

    private long lastBackPressedTime = 0;
    private static final int BACK_PRESS_INTERVAL = 2000; // 2 seconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setStatusBarColor(getResources().getColor(R.color.backgroundDark)); // or any color you define
            getWindow().setNavigationBarColor(getResources().getColor(R.color.backgroundDark));
        }


        startButton = findViewById(R.id.startButton);
        instructionsButton = findViewById(R.id.instructionsButton);

        startButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ConfigActivity.class);
            startActivity(intent);
        });

        instructionsButton.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("How to Play")
                    .setMessage("Explain the word on the card without saying any of the taboo words.\n\n" +
                            "- Tap 'Correct' if guessed.\n" +
                            "- Tap 'Taboo' if a forbidden word is used.\n" +
                            "- Tap 'Pass' to skip the word (limited).")
                    .setPositiveButton("Got it", null)
                    .show();
        });
    }

    @Override
    public void onBackPressed() {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastBackPressedTime < BACK_PRESS_INTERVAL) {
            // Exit the app
            super.onBackPressed();
        } else {
            lastBackPressedTime = currentTime;
            Toast.makeText(this, "Press back again to exit", Toast.LENGTH_SHORT).show();
        }
    }
}
