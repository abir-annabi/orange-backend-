package com.project.app.controller;

import com.project.app.dto.SimpleMovieDto;
import com.project.app.entity.Movie;
import com.project.app.entity.User;
import com.project.app.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/simple-movies")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:4201"}, allowCredentials = "true")
public class SimpleMovieController {
    
    private final MovieRepository movieRepository;
    
    @GetMapping
    public ResponseEntity<List<SimpleMovieDto>> getAllMovies(Authentication authentication,
                                                           @RequestParam(required = false) String status,
                                                           @RequestParam(required = false) String search,
                                                           @RequestParam(required = false, defaultValue = "created_at") String sortBy) {
        User user = (User) authentication.getPrincipal();
        
        List<Movie> movies;
        
        if (search != null && !search.trim().isEmpty()) {
            movies = movieRepository.findByUserAndSearchTerm(user, search.trim());
        } else if (status != null) {
            try {
                Movie.WatchStatus watchStatus = Movie.WatchStatus.valueOf(status.toUpperCase());
                movies = movieRepository.findByUserAndWatchStatusOrderByCreatedAtDesc(user, watchStatus);
            } catch (IllegalArgumentException e) {
                return ResponseEntity.badRequest().build();
            }
        } else {
            if ("release_year".equals(sortBy)) {
                movies = movieRepository.findByUserOrderByReleaseYearDesc(user);
            } else {
                movies = movieRepository.findByUserOrderByCreatedAtDesc(user);
            }
        }
        
        List<SimpleMovieDto> movieDtos = movies.stream()
                .map(SimpleMovieDto::fromEntity)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(movieDtos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<SimpleMovieDto> getMovieById(@PathVariable Long id, Authentication authentication) {
        try {
            User user = (User) authentication.getPrincipal();
            Movie movie = movieRepository.findByIdAndUser(id, user)
                    .orElseThrow(() -> new RuntimeException("Movie not found"));
            return ResponseEntity.ok(SimpleMovieDto.fromEntity(movie));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}