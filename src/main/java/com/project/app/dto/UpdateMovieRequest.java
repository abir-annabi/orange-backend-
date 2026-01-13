package com.project.app.dto;

import com.project.app.entity.Movie;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UpdateMovieRequest {
    
    @Size(max = 200, message = "Title must not exceed 200 characters")
    private String title;
    
    @Size(max = 100, message = "Genre must not exceed 100 characters")
    private String genre;
    
    private Integer releaseYear;
    
    @Size(max = 100, message = "Director must not exceed 100 characters")
    private String director;
    
    @Size(max = 500, message = "Image URL must not exceed 500 characters")
    private String image;
    
    @Size(max = 1000, message = "Description must not exceed 1000 characters")
    private String description;
    
    private Movie.WatchStatus watchStatus;
}