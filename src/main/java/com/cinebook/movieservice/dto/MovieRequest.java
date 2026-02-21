package com.cinebook.movieservice.dto;

public record MovieRequest(
        String title,
        String director,
        String genre,
        Integer durationMinutes
) {
}
