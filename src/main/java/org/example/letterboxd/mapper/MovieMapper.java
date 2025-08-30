package org.example.letterboxd.mapper;


import org.example.letterboxd.entity.Movie;
import org.example.letterboxd.model.MovieDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MovieMapper {
    Movie toMovieEntity(MovieDto movieDto);
    MovieDto toMovieDto(Movie movie);
}
