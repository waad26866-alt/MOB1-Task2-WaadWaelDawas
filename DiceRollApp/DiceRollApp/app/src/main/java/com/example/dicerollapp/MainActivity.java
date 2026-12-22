package com.example.dicerollapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.dicerollapp.databinding.ActivityMainBinding;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    public static ActivityMainBinding mainBinding;
    private ImageView imageView1;
    private Button button1;
    private final Random random = new Random();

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
        rollDice();
        mainBinding.button1.setOnClickListener(v -> rollDice());
    }
    private void rollDice() {
        int diceNumber = random.nextInt(6) + 1;
        int drawableRes;
        switch (diceNumber) {
            case 1:
                drawableRes = R.drawable.dice_1;
                break;
            case 2:
                drawableRes = R.drawable.dice_2;
                break;
            case 3:
                drawableRes = R.drawable.dice_3;
                break;
            case 4:
                drawableRes = R.drawable.dice_4;
                break;
            case 5:
                drawableRes = R.drawable.dice_5;
                break;
            default:
                drawableRes = R.drawable.dice_6;
                break;
        }
        mainBinding.imageView1.setImageResource(drawableRes);
        mainBinding.imageView1.setContentDescription("Dice " + diceNumber);
    }
}