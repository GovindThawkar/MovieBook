package com.example.moviebook.controller;

import com.example.moviebook.model.Movie;
import com.example.moviebook.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PageController {

    @Autowired
    private MovieRepository movieRepository;

    // Home page
    @GetMapping("/")
    public String home() {
        return "index"; 
    }

    // List all movies
    @GetMapping("/movies")
    public String listMovies(Model model) {
        model.addAttribute("movies", movieRepository.findAll());
        return "movies"; // Thymeleaf template movies.html
    }

    // Add movie form
    @GetMapping("/movies/add")
    public String addMovieForm() {
        return "addMovie"; // Thymeleaf template addMovie.html
    }

    // Save new movie
    @PostMapping("/movies/add")
    public String saveMovie(@RequestParam String title,
                            @RequestParam String genre,
                            @RequestParam double rating) {
        Movie movie = new Movie(title, genre, rating);
        movieRepository.save(movie);
        return "redirect:/movies";
    }

    // Movie details page
    @GetMapping("/movies/{id}")
    public String movieDetails(@PathVariable Long id, Model model) {
        Movie movie = movieRepository.findById(id).orElse(null);
        model.addAttribute("movie", movie);
        return "movieDetails"; // Thymeleaf template movieDetails.html
    }
}
