package com.project.app.service;

import com.project.app.dto.CreateMovieRequest;
import com.project.app.dto.MovieDto;
import com.project.app.dto.UpdateMovieRequest;
import com.project.app.entity.Movie;
import com.project.app.entity.User;
import com.project.app.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MovieService {
    
    private final MovieRepository movieRepository;
    
    public MovieDto createMovie(CreateMovieRequest request, User user) {
        Movie movie = new Movie();
        movie.setTitle(request.getTitle());
        movie.setGenre(request.getGenre());
        movie.setReleaseYear(request.getReleaseYear());
        movie.setDirector(request.getDirector());
        movie.setImage(request.getImage());
        movie.setDescription(request.getDescription());
        movie.setWatchStatus(request.getWatchStatus());
        movie.setUser(user);
        
        Movie savedMovie = movieRepository.save(movie);
        return MovieDto.fromEntity(savedMovie);
    }
    
    public List<MovieDto> getAllMovies(User user) {
        return movieRepository.findByUserOrderByCreatedAtDesc(user)
                .stream()
                .map(MovieDto::fromEntity)
                .collect(Collectors.toList());
    }
    
    public MovieDto getMovieById(Long id, User user) {
        Movie movie = movieRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new RuntimeException("Movie not found"));
        return MovieDto.fromEntity(movie);
    }
    
    public MovieDto updateMovie(Long id, UpdateMovieRequest request, User user) {
        Movie movie = movieRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new RuntimeException("Movie not found"));
        
        if (request.getTitle() != null) {
            movie.setTitle(request.getTitle());
        }
        if (request.getGenre() != null) {
            movie.setGenre(request.getGenre());
        }
        if (request.getReleaseYear() != null) {
            movie.setReleaseYear(request.getReleaseYear());
        }
        if (request.getDirector() != null) {
            movie.setDirector(request.getDirector());
        }
        if (request.getImage() != null) {
            movie.setImage(request.getImage());
        }
        if (request.getDescription() != null) {
            movie.setDescription(request.getDescription());
        }
        if (request.getWatchStatus() != null) {
            movie.setWatchStatus(request.getWatchStatus());
        }
        
        Movie updatedMovie = movieRepository.save(movie);
        return MovieDto.fromEntity(updatedMovie);
    }
    
    public void deleteMovie(Long id, User user) {
        Movie movie = movieRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new RuntimeException("Movie not found"));
        movieRepository.delete(movie);
    }
    
    public List<MovieDto> getMoviesByStatus(User user, Movie.WatchStatus status) {
        return movieRepository.findByUserAndWatchStatusOrderByCreatedAtDesc(user, status)
                .stream()
                .map(MovieDto::fromEntity)
                .collect(Collectors.toList());
    }
    
    public List<MovieDto> searchMovies(User user, String searchTerm) {
        return movieRepository.findByUserAndSearchTerm(user, searchTerm)
                .stream()
                .map(MovieDto::fromEntity)
                .collect(Collectors.toList());
    }
    
    public List<MovieDto> getMoviesSorted(User user, String sortBy) {
        List<Movie> movies;
        
        switch (sortBy.toLowerCase()) {
            case "release_year":
                movies = movieRepository.findByUserOrderByReleaseYearDesc(user);
                break;
            case "created_at":
            default:
                movies = movieRepository.findByUserOrderByCreatedAtDesc(user);
                break;
        }
        
        return movies.stream()
                .map(MovieDto::fromEntity)
                .collect(Collectors.toList());
    }
    
    public Page<MovieDto> getMoviesPaginated(User user, int page, int size, String sortBy) {
        Sort sort = Sort.by(Sort.Direction.DESC, sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<Movie> moviePage = movieRepository.findByUser(user, pageable);
        return moviePage.map(MovieDto::fromEntity);
    }
}