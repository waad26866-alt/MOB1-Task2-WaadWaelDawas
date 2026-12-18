package com.example.courses;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;

import com.example.courses.databinding.ActivityMainBinding;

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
        mainBinding.Courses.setLayoutManager(new GridLayoutManager(this, 2));

        List<CourseItem> items = new ArrayList<>();
        items.add(new CourseItem(R.drawable.arch, "Architecture", 58));
        items.add(new CourseItem(R.drawable.auto, "Automotive", 30));
        items.add(new CourseItem(R.drawable.biology, "Biology", 90));
        items.add(new CourseItem(R.drawable.crafts, "Crafts", 121));
        items.add(new CourseItem(R.drawable.business, "Business", 78));
        items.add(new CourseItem(R.drawable.culinary, "Culinary", 118));
        items.add(new CourseItem(R.drawable.design, "Design", 423));
        items.add(new CourseItem(R.drawable.ecology, "Ecology", 28));
        items.add(new CourseItem(R.drawable.engineering, "Engineering", 67));
        items.add(new CourseItem(R.drawable.fashion, "Fashion", 92));
        items.add(new CourseItem(R.drawable.film, "Film", 100));
        items.add(new CourseItem(R.drawable.finance, "Finance", 165));
        items.add(new CourseItem(R.drawable.gaming, "Gaming", 37));
        items.add(new CourseItem(R.drawable.geology, "Geology", 290));
        mainBinding.Courses.setAdapter(new CourseAdapter(items));

    }
    }
