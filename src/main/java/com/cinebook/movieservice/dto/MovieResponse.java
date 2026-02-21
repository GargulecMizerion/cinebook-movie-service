package com.cinebook.movieservice.dto;

public record MovieResponse(
        Long id,
        String title,
        String director,
        String genre,
        Integer durationMinutes
) {
}
