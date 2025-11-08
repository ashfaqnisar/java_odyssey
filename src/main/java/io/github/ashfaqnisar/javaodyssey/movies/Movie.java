package io.github.ashfaqnisar.javaodyssey.movies;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Movie {
    private String title;
    private String director;
    private String genre;
    private int year;
    private double rating;
    private String description;
    private String imdbUrl;
}
