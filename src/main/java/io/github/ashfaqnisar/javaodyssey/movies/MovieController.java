package io.github.ashfaqnisar.javaodyssey.movies;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    public List<Movie> getMovies() {
        System.out.println("Getting all movies");
        return movieService.getMovies();
    }

    @GetMapping("/{title}")
    public Movie getMovie(@PathVariable String title) {
        System.out.println(title);
        return movieService.getMovie(title);
    }
}
