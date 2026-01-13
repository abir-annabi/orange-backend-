package com.project.app.config;

import com.project.app.entity.Movie;
import com.project.app.entity.User;
import com.project.app.repository.MovieRepository;
import com.project.app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

// @Component - Désactivé, remplacé par SimpleDataInitializer
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            // Create test user
            User testUser = new User();
            testUser.setUsername("testuser");
            testUser.setEmail("test@example.com");
            testUser.setPassword(passwordEncoder.encode("password123"));
            testUser = userRepository.save(testUser);
            
            // Create sample movies
            Movie movie1 = new Movie();
            movie1.setTitle("The Shawshank Redemption");
            movie1.setGenre("Drama");
            movie1.setReleaseYear(1994);
            movie1.setDirector("Frank Darabont");
            movie1.setDescription("Two imprisoned men bond over a number of years, finding solace and eventual redemption through acts of common decency.");
            movie1.setWatchStatus(Movie.WatchStatus.WATCHED);
            movie1.setUser(testUser);
            movieRepository.save(movie1);
            
            Movie movie2 = new Movie();
            movie2.setTitle("The Godfather");
            movie2.setGenre("Crime");
            movie2.setReleaseYear(1972);
            movie2.setDirector("Francis Ford Coppola");
            movie2.setDescription("The aging patriarch of an organized crime dynasty transfers control of his clandestine empire to his reluctant son.");
            movie2.setWatchStatus(Movie.WatchStatus.TO_WATCH);
            movie2.setUser(testUser);
            movieRepository.save(movie2);
            
            Movie movie3 = new Movie();
            movie3.setTitle("Pulp Fiction");
            movie3.setGenre("Crime");
            movie3.setReleaseYear(1994);
            movie3.setDirector("Quentin Tarantino");
            movie3.setDescription("The lives of two mob hitmen, a boxer, a gangster and his wife intertwine in four tales of violence and redemption.");
            movie3.setWatchStatus(Movie.WatchStatus.TO_WATCH);
            movie3.setUser(testUser);
            movieRepository.save(movie3);
        }
    }
}