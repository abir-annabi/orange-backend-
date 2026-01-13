package com.project.app.dto;

import com.project.app.entity.Movie;
import java.time.LocalDateTime;

public class SimpleMovieDto {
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
    
    // Constructeurs
    public SimpleMovieDto() {}
    
    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    
    public Integer getReleaseYear() { return releaseYear; }
    public void setReleaseYear(Integer releaseYear) { this.releaseYear = releaseYear; }
    
    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }
    
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Movie.WatchStatus getWatchStatus() { return watchStatus; }
    public void setWatchStatus(Movie.WatchStatus watchStatus) { this.watchStatus = watchStatus; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    // Méthode statique pour créer depuis une entité
    public static SimpleMovieDto fromEntity(Movie movie) {
        SimpleMovieDto dto = new SimpleMovieDto();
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