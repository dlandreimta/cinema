package com.example.cinema;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView lvMovies;
    private MovieAdapter adapter;
    private List<Movie> movieList;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = AppDatabase.getInstance(this);
        lvMovies = findViewById(R.id.lvMovies);
        
        loadMovies();

        // Navigate to Add Movie
        findViewById(R.id.btnAddMovie).setOnClickListener(v -> {
            startActivity(new Intent(this, AddFilmActivity.class));
        });

        // Navigation for other activities
        findViewById(R.id.btnStats).setOnClickListener(v -> {
            startActivity(new Intent(this, StatisticsActivity.class));
        });

        findViewById(R.id.btnMap).setOnClickListener(v -> {
            startActivity(new Intent(this, MapActivity.class));
        });

        findViewById(R.id.btnSettings).setOnClickListener(v -> {
            startActivity(new Intent(this, SettingsActivity.class));
        });
    }

    private void loadMovies() {
        movieList = db.movieDao().getAll();
        if (movieList == null) {
            movieList = new ArrayList<>();
        }
        adapter = new MovieAdapter(this, movieList);
        lvMovies.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadMovies(); // Refresh the list when returning to MainActivity
    }
}
