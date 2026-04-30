echo "# Site Web de Gestion de l'Établissement de l'École Supérieure de Technologie de Fquih Ben Saleh" > README.md
# Gestion d’Établissement

## Description

Ce projet est une application web dédiée à la gestion d’un établissement scolaire.
Il permet de centraliser et automatiser plusieurs tâches administratives et pédagogiques, tout en offrant une interface simple pour les étudiants et les administrateurs.

---

## Fonctionnalités principales

### Administration

* Gestion des **filières**
* Gestion des **étudiants**
* Gestion des **modules**
* Gestion des **notes**
* Gestion des **emplois du temps**
* Publication des **actualités de l’école**

### Gestion des demandes

* Gestion des **demandes de documents**
* Gestion des **réclamations**
* **Acceptation / refus**
* Envoi automatique de **notifications par email**

### Espace Étudiant

Chaque étudiant peut :

* Consulter son **profil**
* Voir ses **notes**
* Envoyer des **demandes**
* Soumettre des **réclamations**

---
## Fonctionnalité Email

Le système envoie des emails automatiquement lors :

* de l’acceptation d’une demande
* du refus d’une demande


## Technologies utilisées

### Front-end

* React JS

### Back-end

* Spring Boot
* Spring Data JPA
* API REST

### Sécurité

* Authentification avec **JWT (JSON Web Token)**

### Base de données

* MySQL

---

## Authentification

Le système utilise une authentification sécurisée basée sur **JWT**, permettant :

* Une connexion sécurisée
* La gestion des rôles (admin / étudiant)
* La protection des routes

---

## ⚙️ Installation et lancement

### Configuration du Backend
* Vérifier le fichier application.properties
* Lancer le Backend (Spring Boot)
#### Méthode 1 : avec IntelliJ
* Ouvrir le dossier backend
* Lancer la classe principale (@SpringBootApplication)
* Cliquer sur Run
#### Méthode 2 : avec terminal
* cd backend
* mvn spring-boot:run
### Lancer le Frontend
* cd frontend
* npm install
* npm start
## Outils utilisés

* **Visual Studio Code** → développement du frontend (React)
* **IntelliJ IDEA** → développement du backend (Spring Boot)
* **Postman** → test des API REST
* **XAMPP** → gestion du serveur local
* **phpMyAdmin** → administration de la base de données MySQL



