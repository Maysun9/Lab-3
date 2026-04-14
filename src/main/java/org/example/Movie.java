package org.example;

import java.util.ArrayList;
import java.util.List;

public class Movie extends Media {
    private int duration;

    public Movie() {
    }

    public Movie(String title, String auteur, String ISBN, double price, int duration) {
        super(title, auteur, ISBN, price);
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void watch(User user) {
        user.getPurchased_media().add(this);
        System.out.println(user.getUser_name() + " is watching: " + getTitle());
    }


    public static List<Movie> recommendSimilarMovies(List<Movie> movieCatalog, String auteur) {
        List<Movie> recommendedMovies = new ArrayList<>();
        for (Movie movie : movieCatalog) {
            if (movie.getAuteur().equalsIgnoreCase(auteur)) {
                recommendedMovies.add(movie);
            }
        }
        return recommendedMovies;
    }


    @Override
    public String getMediaType() {
        return (duration >= 120) ? "Long Movie" : "Movie";
    }


    @Override
    public String toString() {
        return "Movie{" +
                "title='" + getTitle() + '\'' +
                ", auteur='" + getAuteur() + '\'' +
                ", ISBN='" + getISBN() + '\'' +
                ", price=" + getPrice() +
                ", duration=" + duration + " min" +
                ", mediaType='" + getMediaType() + '\'' +
                '}';
    }
}