package com.example;

public class Movie {
    private String movieId;
    private String title;
    private int duration;
    private String language;

    public Movie(String movieId, String title, int duration, String language) {
        this.movieId = movieId;
        this.title = title;

        if (duration > 0) {
            this.duration = duration;
        } else {
            this.duration = 0;
            System.out.println("Invalid duration time");
        }

        this.language = language;
    }

    public String getMovieId() {
        return movieId;
    }

    public String getTitle() {
        return title;
    }

    public int getDuration() {
        return duration;
    }

    public String getLanguage() {
        return language;
    }

    public void displayMovieDetails() {
        System.out.println("Movie ID: " + movieId);
        System.out.println("Title: " + title);
        System.out.println("Duration: " + duration + " mins");
        System.out.println("Language: " + language);
    }
}