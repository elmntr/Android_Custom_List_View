package com.example.practice;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

  ListView listview;
  List<Builds> builds;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        listview = findViewById(R.id.listView);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);


            return insets;



        });

        builds = new ArrayList<>();
        builds.add(new Builds("Lupa", Builds.Element.Fusion, "Heavy"+"\nSword", R.drawable.lupa));
        builds.add(new Builds("Changli", Builds.Element.Fusion, " Sword", R.drawable.changli));
        builds.add(new Builds("Fleurdelys", Builds.Element.Aero, "Sword", R.drawable.fleur));

        CustomAdapter myAdapter = new CustomAdapter(this,builds);
        listview.setAdapter(myAdapter);
    }



    }




