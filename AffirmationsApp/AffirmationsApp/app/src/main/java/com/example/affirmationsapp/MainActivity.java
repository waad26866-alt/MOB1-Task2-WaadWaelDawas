package com.example.affirmationsapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.affirmationsapp.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.List;


public class MainActivity extends AppCompatActivity {
    public static ActivityMainBinding mainBinding;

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
        mainBinding.rvAffirmations.setLayoutManager(new LinearLayoutManager(this));

        // تجهيز قائمة البطاقات الست بالصور والعبارات
        List<AffirmationItem> items = new ArrayList<>();
        items.add(new AffirmationItem(R.drawable.moment, "I am strong enough for this moment."));
        items.add(new AffirmationItem(R.drawable.sunset, "I believe in myself."));
        items.add(new AffirmationItem(R.drawable.sunrise, "Each day is a new opportunity."));
        items.add(new AffirmationItem(R.drawable.road, "Keep moving forward at your own pace."));
        items.add(new AffirmationItem(R.drawable.lake, "Peace begins within me."));
        items.add(new AffirmationItem(R.drawable.flower, "I grow a little every day."));


        // ربط الـ Adapter بالـ RecyclerView
        AffirmationAdapter adapter = new AffirmationAdapter(items);
        mainBinding.rvAffirmations.setAdapter(adapter);
    }
    }
