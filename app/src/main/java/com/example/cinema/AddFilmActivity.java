package com.example.cinema;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddFilmActivity extends AppCompatActivity {

    private EditText etTitle, etYear;
    private Spinner spGenre;
    private RatingBar rbRating;
    private CheckBox cbIs4K;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_film);

        db = AppDatabase.getInstance(this);

        etTitle = findViewById(R.id.etTitle);
        etYear = findViewById(R.id.etYear);
        spGenre = findViewById(R.id.spGenre);
        rbRating = findViewById(R.id.rbRating);
        cbIs4K = findViewById(R.id.cbIs4K);

        // Setup Spinner with genres from resources
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.genres_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spGenre.setAdapter(adapter);

        findViewById(R.id.btnSave).setOnClickListener(v -> saveMovie());
    }

    private void saveMovie() {
        String title = etTitle.getText().toString().trim();
        String yearStr = etYear.getText().toString().trim();
        String genre = spGenre.getSelectedItem().toString();
        float rating = rbRating.getRating();
        boolean is4K = cbIs4K.isChecked();

        if (title.isEmpty() || yearStr.isEmpty()) {
            Toast.makeText(this, getString(R.string.error_fill_fields), Toast.LENGTH_SHORT).show();
            return;
        }

        int year = Integer.parseInt(yearStr);
        Movie movie = new Movie(title, genre, year, rating, is4K);

        // Insert into database
        db.movieDao().insert(movie);

        Toast.makeText(this, getString(R.string.movie_saved), Toast.LENGTH_SHORT).show();
        finish(); // Close activity and return to MainActivity
    }
}
