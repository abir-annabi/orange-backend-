package com.project.app.config;

import com.project.app.entity.Movie;
import com.project.app.entity.User;
import com.project.app.repository.MovieRepository;
import com.project.app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Order(1)
public class SimpleDataInitializer implements CommandLineRunner {
    
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        System.out.println("🔧 Initialisation des données...");
        
        if (userRepository.count() == 0) {
            System.out.println("📝 Création de l'utilisateur de test...");
            
            // Créer l'utilisateur de test manuellement
            User testUser = createTestUser();
            testUser = userRepository.save(testUser);
            System.out.println("✅ Utilisateur créé: " + testUser.getUsername());
            
            // Créer des films de test
            createTestMovies(testUser);
            System.out.println("✅ Films de test créés");
        } else {
            System.out.println("ℹ️ Données déjà initialisées");
        }
    }
    
    private User createTestUser() {
        User user = new User();
        // Utilisation directe des champs au lieu des setters Lombok
        try {
            user.getClass().getDeclaredField("username").setAccessible(true);
            user.getClass().getDeclaredField("username").set(user, "testuser");
            
            user.getClass().getDeclaredField("email").setAccessible(true);
            user.getClass().getDeclaredField("email").set(user, "test@example.com");
            
            user.getClass().getDeclaredField("password").setAccessible(true);
            user.getClass().getDeclaredField("password").set(user, passwordEncoder.encode("password123"));
            
        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la création de l'utilisateur: " + e.getMessage());
            // Fallback: essayer avec les setters
            user.setUsername("testuser");
            user.setEmail("test@example.com");
            user.setPassword(passwordEncoder.encode("password123"));
        }
        
        return user;
    }
    
    private void createTestMovies(User user) {
        // Film 1
        Movie movie1 = new Movie();
        movie1.setTitle("The Shawshank Redemption");
        movie1.setGenre("Drama");
        movie1.setReleaseYear(1994);
        movie1.setDirector("Frank Darabont");
        movie1.setDescription("Two imprisoned men bond over a number of years, finding solace and eventual redemption through acts of common decency.");
        movie1.setWatchStatus(Movie.WatchStatus.WATCHED);
        movie1.setUser(user);
        movieRepository.save(movie1);
        
        // Film 2
        Movie movie2 = new Movie();
        movie2.setTitle("The Godfather");
        movie2.setGenre("Crime");
        movie2.setReleaseYear(1972);
        movie2.setDirector("Francis Ford Coppola");
        movie2.setDescription("The aging patriarch of an organized crime dynasty transfers control of his clandestine empire to his reluctant son.");
        movie2.setWatchStatus(Movie.WatchStatus.TO_WATCH);
        movie2.setUser(user);
        movieRepository.save(movie2);
        
        // Film 3
        Movie movie3 = new Movie();
        movie3.setTitle("Pulp Fiction");
        movie3.setGenre("Crime");
        movie3.setReleaseYear(1994);
        movie3.setDirector("Quentin Tarantino");
        movie3.setDescription("The lives of two mob hitmen, a boxer, a gangster and his wife intertwine in four tales of violence and redemption.");
        movie3.setWatchStatus(Movie.WatchStatus.TO_WATCH);
        movie3.setUser(user);
        movieRepository.save(movie3);
    }
}