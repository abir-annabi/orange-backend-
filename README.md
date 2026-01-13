# Movie Watchlist Backend - Spring Boot

Backend API pour une application de gestion de watchlist de films, développé avec Spring Boot, Spring Security, et JWT.

## 🚀 Fonctionnalités

- ✅ **Authentification JWT** - Inscription, connexion sécurisée
- ✅ **CRUD Films** - Créer, lire, mettre à jour, supprimer des films
- ✅ **Filtrage** - Par statut (regardé/à regarder)
- ✅ **Recherche** - Par titre, genre, réalisateur
- ✅ **Tri** - Par date de création ou année de sortie
- ✅ **Pagination** - Pour de grandes listes
- ✅ **Sécurité** - Protection des routes, isolation des données par utilisateur

## 🛠️ Technologies

- **Java 17**
- **Spring Boot 4.0.1**
- **Spring Security** - Authentification et autorisation
- **Spring Data JPA** - Accès aux données
- **JWT** - Tokens d'authentification
- **H2 Database** - Base de données en mémoire (développement)
- **PostgreSQL** - Base de données production (configurable)
- **Lombok** - Réduction du code boilerplate
- **Maven** - Gestion des dépendances

## 📋 Prérequis

- Java 17 ou supérieur
- Maven 3.6 ou supérieur

## 🚀 Installation et Démarrage

### 1. Cloner le projet
```bash
git clone <votre-repo>
cd Orange
```

### 2. Démarrer l'application
```bash
# Avec Maven Wrapper (recommandé)
./mvnw spring-boot:run

# Ou avec Maven installé
mvn spring-boot:run
```

### 3. Accéder à l'application
- **API Base URL**: http://localhost:8080/api
- **Console H2**: http://localhost:8080/h2-console

## 🗄️ Base de Données

### Configuration H2 (Développement)
La base de données H2 est configurée par défaut pour le développement :

- **URL**: `jdbc:h2:mem:testdb`
- **Username**: `sa`
- **Password**: `password`
- **Console**: http://localhost:8080/h2-console

### Données de Test
Un utilisateur de test est créé automatiquement :
- **Username**: `testuser`
- **Password**: `password123`
- **Email**: `test@example.com`

Quelques films d'exemple sont également ajoutés.

## 📚 Documentation API

Consultez le fichier [API_DOCUMENTATION.md](./API_DOCUMENTATION.md) pour :
- Tous les endpoints disponibles
- Exemples de requêtes et réponses
- Codes d'erreur
- Exemples d'utilisation avec JavaScript/React

## 🔧 Configuration

### Variables d'Environnement
Vous pouvez configurer l'application via `application.properties` ou variables d'environnement :

```properties
# Base de données
spring.datasource.url=jdbc:postgresql://localhost:5432/moviedb
spring.datasource.username=your_username
spring.datasource.password=your_password

# JWT
app.jwt.secret=your-secret-key
app.jwt.expiration=86400000

# CORS
app.cors.allowed-origins=http://localhost:3000,http://localhost:3001
```

### Profils Spring
```bash
# Profil de développement (défaut)
./mvnw spring-boot:run

# Profil de production
./mvnw spring-boot:run -Dspring.profiles.active=prod
```

## 🧪 Tests

```bash
# Exécuter tous les tests
./mvnw test

# Exécuter avec couverture
./mvnw test jacoco:report
```

## 📦 Build

```bash
# Créer le JAR
./mvnw clean package

# Exécuter le JAR
java -jar target/Orange-0.0.1-SNAPSHOT.jar
```

## 🔒 Sécurité

### Authentification
L'API utilise JWT pour l'authentification. Après connexion :

1. Récupérez le token depuis `/api/auth/login`
2. Incluez-le dans l'en-tête : `Authorization: Bearer <token>`

### CORS
CORS est configuré pour accepter les requêtes depuis `http://localhost:3000` par défaut.

## 🚀 Déploiement

### Docker (Optionnel)
```dockerfile
FROM openjdk:17-jdk-slim
COPY target/Orange-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

```bash
# Build et run
docker build -t movie-watchlist-backend .
docker run -p 8080:8080 movie-watchlist-backend
```

## 📁 Structure du Projet

```
src/main/java/com/project/app/
├── config/          # Configuration (Security, JWT, CORS)
├── controller/      # Contrôleurs REST
├── dto/            # Data Transfer Objects
├── entity/         # Entités JPA
├── exception/      # Gestion des exceptions
├── repository/     # Repositories JPA
├── service/        # Services métier
└── OrangeApplication.java
```

## 🤝 Intégration Frontend

### Exemple avec React/Axios
```javascript
// Configuration API
const API_BASE_URL = 'http://localhost:8080/api';

// Connexion
const login = async (username, password) => {
  const response = await axios.post(`${API_BASE_URL}/auth/login`, {
    username, password
  });
  localStorage.setItem('token', response.data.token);
  return response.data;
};

// Récupérer les films
const getMovies = async () => {
  const token = localStorage.getItem('token');
  const response = await axios.get(`${API_BASE_URL}/movies`, {
    headers: { Authorization: `Bearer ${token}` }
  });
  return response.data;
};
```

## 🐛 Dépannage

### Problèmes Courants

1. **Port 8080 déjà utilisé**
   ```properties
   server.port=8081
   ```

2. **Erreur de connexion à la base de données**
   - Vérifiez la configuration dans `application.properties`
   - Assurez-vous que H2 est bien configuré

3. **Erreurs JWT**
   - Vérifiez que le secret JWT est configuré
   - Assurez-vous que le token n'est pas expiré

## 📞 Support

Pour toute question ou problème :
1. Consultez la documentation API
2. Vérifiez les logs de l'application
3. Testez avec les données d'exemple

## 📄 Licence

Ce projet est développé dans le cadre du test technique Orange 2026.

---

**Prêt à développer votre frontend !** 🎬✨