package com.project.app.repository;

import com.project.app.entity.Movie;
import com.project.app.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
    
    List<Movie> findByUserOrderByCreatedAtDesc(User user);
    
    List<Movie> findByUserAndWatchStatusOrderByCreatedAtDesc(User user, Movie.WatchStatus watchStatus);
    
    Optional<Movie> findByIdAndUser(Long id, User user);
    
    @Query("SELECT m FROM Movie m WHERE m.user = :user AND " +
           "(LOWER(m.title) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(m.genre) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
           "LOWER(m.director) LIKE LOWER(CONCAT('%', :search, '%')))")
    List<Movie> findByUserAndSearchTerm(@Param("user") User user, @Param("search") String search);
    
    @Query("SELECT m FROM Movie m WHERE m.user = :user ORDER BY m.releaseYear DESC")
    List<Movie> findByUserOrderByReleaseYearDesc(@Param("user") User user);
    

    
    Page<Movie> findByUser(User user, Pageable pageable);
}