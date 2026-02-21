package com.cinebook.movieservice.service;

import com.cinebook.movieservice.dto.MovieRequest;
import com.cinebook.movieservice.dto.MovieResponse;
import com.cinebook.movieservice.entity.Movie;
import com.cinebook.movieservice.mapper.MovieMapper;
import com.cinebook.movieservice.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;
    private final  MovieMapper movieMapper;

    public List<MovieResponse> getAllMovies() {
        return movieRepository.findAll().stream()
                .map(movieMapper::mapToDTO)
                .toList();
    }

    public MovieResponse addMovie(MovieRequest request) {
        Movie movieToSave = movieMapper.mapToEntity(request);
        movieRepository.save(movieToSave);
        return  movieMapper.mapToDTO(movieToSave);
    }
}
