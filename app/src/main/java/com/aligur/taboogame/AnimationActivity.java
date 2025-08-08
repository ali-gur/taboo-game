package com.aligur.taboogame;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AnimationActivity extends AppCompatActivity {

    private TextView countdownText;
    private final String[] countdownValues = {"3", "2", "1", "Start!"};
    private int index = 0;
    private static final int DELAY_MS = 1000; // 1 second
    private Handler handler = new Handler();

    private Runnable countdownRunnable = new Runnable() {
        @Override
        public void run() {
            if (index < countdownValues.length) {
                countdownText.setText(countdownValues[index]);
                index++;
                handler.postDelayed(this, DELAY_MS);
            } else {
                // Animation complete → Go to GameActivity
                Intent gameIntent = new Intent(AnimationActivity.this, GameActivity.class);
                gameIntent.putExtras(getIntent()); // forward all extras like TurnState
                startActivity(gameIntent);
                finish(); // prevent back to animation
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_animation);

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setStatusBarColor(getResources().getColor(R.color.backgroundDark));
            getWindow().setNavigationBarColor(getResources().getColor(R.color.backgroundDark));
        }

        countdownText = findViewById(R.id.countdownText);
        handler.post(countdownRunnable);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(countdownRunnable); // Cleanup
    }
} 