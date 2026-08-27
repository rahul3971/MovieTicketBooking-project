package com.example;

import java.util.List;
import java.util.ArrayList;

public class Theater {
    private String theaterId;
    private String name;
    private String location;
    private List<Movie> movies;

    public Theater(String theaterId, String name, String location) {
        this.theaterId = theaterId;
        this.name = name;
        this.location = location;
        this.movies = new ArrayList<>();
    }

    public void addMovie(Movie movie) {
        movies.add(movie);
    }

    public void displayAllMovies() {
        for (Movie movie : movies) {
            movie.displayMovieDetails();
            System.out.println("------------------");
        }
    }
}
