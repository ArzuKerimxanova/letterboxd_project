package org.example.letterboxd.service;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.letterboxd.entity.Movie;
import org.example.letterboxd.exception.NotFoundException;
import org.example.letterboxd.mapper.MovieMapper;
import org.example.letterboxd.model.MovieDto;
import org.example.letterboxd.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class MovieService {
    private final MovieRepository movieRepository;
    private final MovieMapper movieMapper;

    public void addMovie(MovieDto movieDto){
        log.info("Adding a new movie: {}", movieDto.getTitle());
       Movie movie = movieMapper.toMovieEntity(movieDto);
       movieRepository.save(movie);
       log.info("Added movie: {}", movieDto.getTitle());
    }

    public List<MovieDto> getAllMovies(){
        log.info("Getting all movies");
        List<Movie> movies = movieRepository.findAll();
        return movies.stream()
                .map(movieMapper::toMovieDto)
                .toList();
    }


    public List<MovieDto> getMovieByTitle(String title){
        log.info("Searching movie by title: {}", title);
        List<Movie> movies=movieRepository.findByTitle(title);
        if(movies.isEmpty()){
            throw new NotFoundException("Movie not found");
        }
        return movies.stream()
                .map(movieMapper::toMovieDto)
                .toList();
    }

    public List<MovieDto> getMovieByGenre(String genre){
        log.info("Searching movies by genre: {}", genre);
        List<Movie> movies=movieRepository.findByGenre(genre);
        if(movies.isEmpty()){
            throw new NotFoundException("No movies found for genre: " + genre);
        }
        return movies.stream().map(movieMapper::toMovieDto).toList();
    }

}
