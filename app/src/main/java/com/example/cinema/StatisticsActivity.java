package com.example.cinema;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StatisticsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_statistics);

        BarChartView barChart = findViewById(R.id.barChart);
        AppDatabase db = AppDatabase.getInstance(this);

        // Fetch data from Room and prepare for the chart
        List<Movie> movies = db.movieDao().getAll();
        Map<String, Integer> stats = new HashMap<>();

        // Grouping movies by rating (rounded to nearest integer for simple bar chart)
        for (Movie movie : movies) {
            String ratingLabel = String.valueOf((int) movie.getRating());
            stats.put(ratingLabel, stats.getOrDefault(ratingLabel, 0) + 1);
        }

        barChart.setData(stats);
    }
}
