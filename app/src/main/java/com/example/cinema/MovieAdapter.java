package com.example.cinema;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class MovieAdapter extends ArrayAdapter<Movie> {
    private Context context;
    private List<Movie> movies;

    public MovieAdapter(@NonNull Context context, List<Movie> movies) {
        super(context, R.layout.movie_item, movies);
        this.context = context;
        this.movies = movies;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.movie_item, parent, false);
        }

        Movie movie = movies.get(position);

        ImageView ivIcon = convertView.findViewById(R.id.ivGenreIcon);
        TextView tvTitle = convertView.findViewById(R.id.tvMovieTitle);
        TextView tvRating = convertView.findViewById(R.id.tvMovieRating);

        tvTitle.setText(movie.getTitle());
        tvRating.setText(context.getString(R.string.rating_format, movie.getRating()));

        // Simple icon selection based on genre (example)
        if (movie.getGenre() != null && movie.getGenre().equalsIgnoreCase("Action")) {
            ivIcon.setImageResource(android.R.drawable.ic_menu_compass);
        } else {
            ivIcon.setImageResource(android.R.drawable.ic_menu_gallery);
        }

        return convertView;
    }
}
