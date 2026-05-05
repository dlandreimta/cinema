package com.example.cinema;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.io.Serializable;

@Entity(tableName = "movies")
public class Movie implements Serializable {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String title;
    private String genre;
    private int year;
    private float rating;
    private boolean is4K;

    public Movie(String title, String genre, int year, float rating, boolean is4K) {
        this.title = title;
        this.genre = genre;
        this.year = year;
        this.rating = rating;
        this.is4K = is4K;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }

    public boolean isIs4K() { return is4K; }
    public void setIs4K(boolean is4K) { this.is4K = is4K; }
}
