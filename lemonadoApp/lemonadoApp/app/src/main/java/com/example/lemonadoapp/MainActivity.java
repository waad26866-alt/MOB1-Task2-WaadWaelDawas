package com.example.lemonadoapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.lemonadoapp.databinding.ActivityMainBinding;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    public static ActivityMainBinding mainBinding;
    private static final String STATE_KEY = "state";
    private static final String SQUEEZE_KEY = "squeeze";
    private final int[] images = {
            R.drawable.lemon_tree,
            R.drawable.lemon_squeeze,
            R.drawable.lemon_drink,
            R.drawable.lemon_restart
    };
    private final String[] texts = {
            "Tap to the lemon tree to select a lemon.",
            "Keep tapping the lemon to squeeze it.",
            "Tap the lemonade to drink it.",
            "Tap the empty glass to start again."
    };
    private final Random random = new Random();
    private int currentState = 1;
    private int squeezeRemaining = 0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        if (savedInstanceState != null) {
           currentState = savedInstanceState.getInt(STATE_KEY, 1);
           squeezeRemaining = savedInstanceState.getInt(SQUEEZE_KEY, 0);
       }
        updateUi();
        mainBinding.lemonImage.setOnClickListener(v -> handleImageClick());
    }
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(STATE_KEY, currentState);
        outState.putInt(SQUEEZE_KEY, squeezeRemaining);
    }
    private void handleImageClick() {
        if (currentState == 1) {
            squeezeRemaining = random.nextInt(4) + 2;
            currentState = 2;
        } else if (currentState == 2) {
            squeezeRemaining--;
            if (squeezeRemaining <= 0) {
                currentState = 3;
            }
        } else if (currentState == 3) {
            currentState = 4;
        } else {
            currentState = 1;
        }

        updateUi();
    }

    private void updateUi() {
        int index = currentState - 1;
        mainBinding.lemonImage.setImageResource(images[index]);
        mainBinding.Text.setText(texts[index]);
    }
}

