# Système de Login Bibliothèque

Application Spring Boot avec système d'authentification pour distinguer les adhérents et les bibliothécaires.

## Fonctionnalités

- Authentification par nom d'utilisateur et mot de passe
- Distinction entre adhérents et bibliothécaires (admins)
- Hachage sécurisé des mots de passe avec BCrypt
- API REST pour l'authentification
- Interface web de test

## Configuration

### Base de données PostgreSQL

1. Installer PostgreSQL
2. Créer une base de données nommée `bibliotheque`
3. Modifier les paramètres de connexion dans `application.properties` si nécessaire

### Configuration de l'application

Les paramètres de connexion à la base de données sont dans `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/bibliotheque
spring.datasource.username=postgres
spring.datasource.password=password
```

## Utilisation

### Démarrage de l'application

```bash
mvn spring-boot:run
```

### Interface web

Accédez à `http://localhost:8080/login.html` pour tester le système de login.

### API REST

**Endpoint de login:**
```
POST /api/auth/login
Content-Type: application/json

{
  "nom": "admin",
  "motDePasse": "password"
}
```

**Réponse:**
```json
{
  "success": true,
  "message": "Connexion réussie - Bibliothécaire",
  "typeUtilisateur": "BIBLIOTHECAIRE",
  "nom": "Dupont",
  "prenom": "Marie",
  "identifiant": "BIB001"
}
```

## Comptes de test

### Bibliothécaire (Admin)
- **Nom:** admin
- **Mot de passe:** password
- **Matricule:** BIB001
- **Nom complet:** Marie Dupont

### Adhérents
- **Nom:** adherent1
- **Mot de passe:** password
- **Numéro:** ADH001
- **Nom complet:** Jean Martin

- **Nom:** adherent2
- **Mot de passe:** password
- **Numéro:** ADH002
- **Nom complet:** Sophie Bernard

## Structure de la base de données

- **utilisateurs:** Table de base pour tous les utilisateurs
- **adherents:** Informations spécifiques aux adhérents
- **bibliothecaires:** Informations spécifiques aux bibliothécaires

## Technologies utilisées

- Spring Boot 3.4.8
- Spring Data JPA
- PostgreSQL
- Spring Security (pour le hachage des mots de passe)
- HTML/CSS/JavaScript (interface de test)

