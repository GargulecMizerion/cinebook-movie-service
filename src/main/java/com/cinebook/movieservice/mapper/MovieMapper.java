package com.cinebook.movieservice.mapper;

import com.cinebook.movieservice.dto.MovieRequest;
import com.cinebook.movieservice.dto.MovieResponse;
import com.cinebook.movieservice.entity.Movie;
import org.springframework.stereotype.Component;

@Component
public class MovieMapper {

    public Movie mapToEntity(MovieRequest request){
        Movie movie = new Movie();
        movie.setTitle(request.title());
        movie.setDirector(request.director());
        movie.setGenre(request.genre());
        movie.setDurationMinutes(request.durationMinutes());
        return  movie;
    }

    public MovieResponse mapToDTO(Movie movie){
        return new MovieResponse(movie.getId(), movie.getTitle(), movie.getDirector(), movie.getGenre(),
                movie.getDurationMinutes());
    }
}
