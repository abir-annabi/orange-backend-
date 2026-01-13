package com.project.app.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.project.app.dto.CreateMovieRequest;
import com.project.app.dto.MovieDto;
import com.project.app.dto.UpdateMovieRequest;
import com.project.app.entity.Movie;
import com.project.app.entity.User;
import com.project.app.service.MovieService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:4201"}, allowCredentials = "true")
public class MovieController {
    
    private final MovieService movieService;
    
    @PostMapping
    public ResponseEntity<MovieDto> createMovie(@Valid @RequestBody CreateMovieRequest request, 
                                              Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        MovieDto movie = movieService.createMovie(request, user);
        return ResponseEntity.status(HttpStatus.CREATED).body(movie);
    }
    
    @GetMapping
    public ResponseEntity<List<MovieDto>> getAllMovies(Authentication authentication,
                                                     @RequestParam(required = false) String status,
                                                     @RequestParam(required = false) String search,
                                                     @RequestParam(required = false, defaultValue = "created_at") String sortBy) {
        User user = (User) authentication.getPrincipal();
        
        List<MovieDto> movies;
        
        if (search != null && !search.trim().isEmpty()) {
            movies = movieService.searchMovies(user, search.trim());
        } else if (status != null) {
            try {
                Movie.WatchStatus watchStatus = Movie.WatchStatus.valueOf(status.toUpperCase());
                movies = movieService.getMoviesByStatus(user, watchStatus);
            } catch (IllegalArgumentException e) {
                return ResponseEntity.badRequest().build();
            }
        } else {
            movies = movieService.getMoviesSorted(user, sortBy);
        }
        
        return ResponseEntity.ok(movies);
    }
    
    @GetMapping("/paginated")
    public ResponseEntity<Page<MovieDto>> getMoviesPaginated(Authentication authentication,
                                                           @RequestParam(defaultValue = "0") int page,
                                                           @RequestParam(defaultValue = "10") int size,
                                                           @RequestParam(defaultValue = "createdAt") String sortBy) {
        User user = (User) authentication.getPrincipal();
        Page<MovieDto> movies = movieService.getMoviesPaginated(user, page, size, sortBy);
        return ResponseEntity.ok(movies);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MovieDto> getMovieById(@PathVariable Long id, Authentication authentication) {
        try {
            User user = (User) authentication.getPrincipal();
            MovieDto movie = movieService.getMovieById(id, user);
            return ResponseEntity.ok(movie);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<MovieDto> updateMovie(@PathVariable Long id, @Valid @RequestBody UpdateMovieRequest request,
                                              Authentication authentication) {
        try {
            User user = (User) authentication.getPrincipal();
            MovieDto movie = movieService.updateMovie(id, request, user);
            return ResponseEntity.ok(movie);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable Long id, Authentication authentication) {
        try {
            User user = (User) authentication.getPrincipal();
            movieService.deleteMovie(id, user);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<MovieDto>> getMoviesByStatus(@PathVariable String status, Authentication authentication) {
        try {
            User user = (User) authentication.getPrincipal();
            Movie.WatchStatus watchStatus = Movie.WatchStatus.valueOf(status.toUpperCase());
            List<MovieDto> movies = movieService.getMoviesByStatus(user, watchStatus);
            return ResponseEntity.ok(movies);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<MovieDto>> searchMovies(@RequestParam String q,Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        List<MovieDto> movies = movieService.searchMovies(user, q);
        return ResponseEntity.ok(movies);   
        }
}