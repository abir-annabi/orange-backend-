package com.project.app.dto;

import com.project.app.entity.Movie;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class MovieDto {
    private Long id;
    private String title;
    private String genre;
    private Integer releaseYear;
    private String director;
    private String image;
    private String description;
    private Movie.WatchStatus watchStatus;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    public static MovieDto fromEntity(Movie movie) {
        MovieDto dto = new MovieDto();
        dto.setId(movie.getId());
        dto.setTitle(movie.getTitle());
        dto.setGenre(movie.getGenre());
        dto.setReleaseYear(movie.getReleaseYear());
        dto.setDirector(movie.getDirector());
        dto.setImage(movie.getImage());
        dto.setDescription(movie.getDescription());
        dto.setWatchStatus(movie.getWatchStatus());
        dto.setCreatedAt(movie.getCreatedAt());
        dto.setUpdatedAt(movie.getUpdatedAt());
        return dto;
    }
}