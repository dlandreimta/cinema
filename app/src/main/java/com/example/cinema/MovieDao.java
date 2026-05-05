package com.example.cinema;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface MovieDao {
    @Insert
    void insert(Movie movie);

    @Query("SELECT * FROM movies")
    List<Movie> getAll();

    @Delete
    void delete(Movie movie);

    // Custom query: filter by year
    @Query("SELECT * FROM movies WHERE year = :year")
    List<Movie> getMoviesByYear(int year);
}
