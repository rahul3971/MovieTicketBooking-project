package com.example;

public class MovieDetails {
    private String movieId;
    private String title;
    private int duration;
    private String language;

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

    public void setTitle(String title) {
        if (title != null && !title.isEmpty()) {
            this.title = title;
        }
    }

    public void setDuration(int duration) {
        if (duration > 0) {
            this.duration = duration;
        } else {
            System.out.println("Invalid duration time");
        }
    }

    public void setLanguage(String language) {
        if (language != null && !language.isEmpty()) {
            this.language = language;
        }
    }

     public void displayMovieDetails() {
        System.out.println("MOVIE ID: " + movieId);
        System.out.println("MOVIE TITLE: " + title);
        System.out.println("MOVIE DURATION: " + duration);
        System.out.println("MOVIE LANGUAGE: " + language);
    }
}
