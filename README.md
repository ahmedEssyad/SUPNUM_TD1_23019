# Server Management System - TD1 Architecture SOA & WebServices

Système de gestion et de monitoring des serveurs pour un data center.

## Description

Cette application Spring Boot fournit une API REST complète pour la gestion des serveurs dans un environnement de data center. Elle permet de créer, lister, renommer, démarrer, arrêter et supprimer des serveurs.

## Technologies utilisées

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **PostgreSQL** (ou H2 pour le développement)
- **Swagger/OpenAPI 3** pour la documentation API
- **Maven** pour la gestion des dépendances

## Structure du projet

```
src/
├── main/
│   ├── java/com/supnum/servermanagement/
│   │   ├── ServerManagementApplication.java
│   │   ├── config/
│   │   │   └── OpenApiConfig.java
│   │   ├── controller/
│   │   │   └── ServerController.java
│   │   ├── model/
│   │   │   └── Server.java
│   │   ├── repository/
│   │   │   └── ServerRepository.java
│   │   └── service/
│   │       └── ServerService.java
│   └── resources/
│       └── application.properties
└── test/
```

## Installation et Configuration

### Prérequis

- Java 17 ou supérieur
- Maven 3.6+
- PostgreSQL (optionnel, H2 peut être utilisé pour le développement)

### Configuration de la base de données

#### Option 1: PostgreSQL

1. Créer une base de données PostgreSQL :
```sql
CREATE DATABASE serverdb;
```

2. Configurer les credentials dans `application.properties` :
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/serverdb
spring.datasource.username=postgres
spring.datasource.password=postgres
```

#### Option 2: H2 (pour le développement)

Dans `application.properties`, commenter PostgreSQL et décommenter H2 :
```properties
spring.datasource.url=jdbc:h2:mem:serverdb
spring.h2.console.enabled=true
```

### Lancement de l'application

```bash
mvn clean install
mvn spring-boot:run
```

L'application sera accessible sur : `http://localhost:8080`

## API Documentation (Swagger/OpenAPI)

Une fois l'application démarrée, accédez à :

- **Swagger UI** : http://localhost:8080/swagger-ui.html
- **API Docs (JSON)** : http://localhost:8080/api-docs

## Endpoints REST

### 1. Créer un serveur
- **POST** `/api/servers`
- **Body** : JSON avec `name`, `ipAddress`, `status`

### 2. Lister tous les serveurs
- **GET** `/api/servers`

### 3. Récupérer un serveur par ID
- **GET** `/api/servers/{id}`

### 4. Renommer un serveur
- **PUT** `/api/servers/{id}/rename?newName={nom}`

### 5. Récupérer le statut d'un serveur
- **GET** `/api/servers/{id}/status`

### 6. Démarrer un serveur
- **PUT** `/api/servers/{id}/start`

### 7. Arrêter un serveur
- **PUT** `/api/servers/{id}/stop`

### 8. Supprimer un serveur
- **DELETE** `/api/servers/{id}`
- **Note** : Un serveur en cours d'exécution ne peut pas être supprimé

## Exemples de requêtes

### Créer un serveur
```bash
curl -X POST http://localhost:8080/api/servers \
  -H "Content-Type: application/json" \
  -d '{
    "name": "serveur-web-01",
    "ipAddress": "192.168.1.100",
    "status": false
  }'
```

### Lister tous les serveurs
```bash
curl http://localhost:8080/api/servers
```

### Démarrer un serveur
```bash
curl -X PUT http://localhost:8080/api/servers/1/start
```

### Arrêter un serveur
```bash
curl -X PUT http://localhost:8080/api/servers/1/stop
```

### Supprimer un serveur
```bash
curl -X DELETE http://localhost:8080/api/servers/1
```

## Modèle de données

### Server
- `id` (Long) : Identifiant unique
- `name` (String) : Nom du serveur (unique)
- `ipAddress` (String) : Adresse IP du serveur
- `status` (Boolean) : Statut du serveur (true = démarré, false = arrêté)

## Règles métier

1. Le nom d'un serveur doit être unique
2. L'adresse IP doit être valide (format IPv4)
3. Un serveur en cours d'exécution (`status = true`) ne peut pas être supprimé
4. Par défaut, un nouveau serveur est créé avec `status = false`

## Auteur

SUPNUM TD1 - Matricule: 23019
