package io.github.ashfaqnisar.javaodyssey.movies;

import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

@Service
public class MovieService {
    private List<Movie> movies = new ArrayList<>();

    public MovieService() {
        movies.add(new Movie("The Dark Knight", "Christopher Nolan", "Action", 2008, 9.0, "A superhero movie about a man who becomes a superhero and fights crime.", "https://www.imdb.com/title/tt0468569/"));
        movies.add(new Movie("Joker", "Todd Phillips", "Drama", 2019, 8.5, "A superhero movie about a man who becomes a superhero and fights crime.", "https://www.imdb.com/title/tt7286456/"));
        movies.add(new Movie("The Godfather", "Francis Ford Coppola", "Crime", 1972, 9.2, "A crime movie about a man who becomes a crime lord and fights crime.", "https://www.imdb.com/title/tt0068646/"));
        movies.add(new Movie("Just Like That", "Sarah Jessica Parker", "Drama", 2021, 7.0, "A drama movie about a woman who becomes a woman and fights crime.", "https://www.imdb.com/title/tt1392190/"));
    }

    public List<Movie> getMovies() {
        return movies.stream().sorted(Comparator.comparing(Movie::getTitle)).collect(Collectors.toList());
    }

    public List<Movie> getMoviesByGenre(String genre) {
        return movies.stream().filter(movie -> movie.getGenre().equals(genre)).collect(Collectors.toList());
    }

    public Movie getMovie(String title) {
        return movies.stream().filter(movie -> (movie.getTitle()).equalsIgnoreCase(title)).findFirst().orElse(null);
    }
    
}
