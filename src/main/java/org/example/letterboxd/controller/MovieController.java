package org.example.letterboxd.controller;


import lombok.RequiredArgsConstructor;
import org.example.letterboxd.model.MovieDto;
import org.example.letterboxd.service.MovieService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
@RequiredArgsConstructor
public class MovieController {
    private final MovieService movieService;

    @PostMapping("/add")
    @ResponseStatus(HttpStatus.OK)
    public void addMovie(MovieDto movieDto) {
     movieService.addMovie(movieDto);
    }


    @GetMapping
    public ResponseEntity<?> getAllMovies() {
        List<MovieDto> movies = movieService.getAllMovies();
        return ResponseEntity.ok(movies);
    }


    @GetMapping("/search")
    public ResponseEntity<?> getMovieByTitle( String title) {
        List<MovieDto> movies = movieService.getMovieByTitle(title);
        return ResponseEntity.ok(movies);
    }


    @GetMapping("/genre")
    public ResponseEntity<?> getMovieByGenre( String genre) {
        List<MovieDto> movies = movieService.getMovieByGenre(genre);
        return ResponseEntity.ok(movies);
    }
}
