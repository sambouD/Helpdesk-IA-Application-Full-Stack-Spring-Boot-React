# 🤖 AI Helpdesk

Application web Full Stack de gestion de tickets de support développée avec **Spring Boot 4** et **React**.

Le projet simule une plateforme de support technique où les utilisateurs peuvent créer des tickets, échanger avec les agents et bénéficier d'une assistance alimentée par l'IA.

---

## 📌 Objectifs du projet

Ce projet personnel a pour objectif de mettre en pratique :

- Architecture REST
- Authentification JWT
- Spring Security
- Gestion des rôles
- React + Vite
- PostgreSQL / MySQL
- Documentation OpenAPI
- Bonnes pratiques de développement
- Intégration d'une assistance IA

---

## 🛠 Stack technique

### Backend

- Java 21
- Spring Boot 4
- Spring Security
- JWT
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- OpenAPI / Swagger

### Frontend

- React
- Vite
- JavaScript

---

## Fonctionnalités

### Authentification

- Inscription utilisateur
- Connexion
- Authentification JWT
- Spring Security
- Routes protégées

### Gestion des utilisateurs

- USER
- SUPPORT
- MANAGER
- ADMIN

### Gestion des tickets (En cours)

- Création de ticket
- Liste des tickets
- Affectation
- Gestion du statut

### IA (À venir)

- Suggestion automatique de réponses
- Résumé des conversations
- Génération de solutions
- Recherche intelligente

---

## Architecture

```
Backend

Controller
↓

Service
↓

Repository
↓

Database

Frontend

React Components
↓

REST API

↓

Spring Boot
```

---

## API

### Auth

```
POST /api/auth/register
POST /api/auth/login
```

### Tickets

```
POST /api/tickets
GET /api/tickets
GET /api/tickets/{id}
PUT /api/tickets/{id}
DELETE /api/tickets/{id}
```

---

## Structure du projet

```
backend
│
├── config
├── security
├── auth
├── ticket
├── comment
├── user
├── repository
├── dto
├── service
└── controller

frontend
│
├── src
├── pages
├── components
├── services
└── hooks
```

---

## Lancer le projet

### Backend

```bash
mvn spring-boot:run
```

### Frontend

```bash
npm install
npm run dev
```

---

## État du projet

✅ Authentification JWT

✅ Spring Security

✅ Gestion des rôles

🚧 Gestion des tickets

⏳ Commentaires

⏳ Dashboard

⏳ IA Assistant

---

## Auteur

Développé par **Sambou Douc** dans le cadre d'un projet personnel Full Stack Java / React.


## Configuration

Créer un fichier `application.properties` dans :

backend-helpdesk-ai/src/main/resources/

avec les variables nécessaires :
- connexion base de données
- clé JWT
- expiration du token
