# Architecture Microservices – Application E-Commerce

## 1. Présentation du projet

Ce projet consiste à développer une application e-commerce basée sur une **architecture microservices**, en utilisant Spring Boot et Spring Cloud.

L'application est divisée en plusieurs services indépendants, chacun responsable d'une fonctionnalité métier spécifique. Les services communiquent entre eux via des API REST et utilisent un mécanisme de découverte de services.

## 2. Architecture des microservices

### 1. Discovery Server — Eureka (Port 8761)
- Centralise l'enregistrement des microservices.
- Permet à chaque service de s'enregistrer automatiquement au démarrage.
- Maintient un registre des services disponibles et de leur état.
- Permet aux composants de découvrir les services sans configurer manuellement leurs adresses.

### 2. Configuration Server (Port 8888)
- Centralise la configuration des différentes applications.
- Fournit les propriétés de configuration aux microservices au démarrage.
- Évite la duplication des configurations entre les services.
- Facilite la maintenance et la gestion des paramètres.

### 3. API Gateway (Port 8080)
- Constitue le point d'entrée unique de l'architecture.
- Reçoit les requêtes HTTP des clients.
- Redirige chaque requête vers le microservice correspondant.
- Utilise la découverte de services et le load balancing pour localiser les instances disponibles.

### 4. Customer Service (Port 8081)
- Gère les informations des clients.
- Permet les opérations CRUD (création, consultation, modification et suppression).
- Stocke les informations des clients dans sa propre base de données H2.
- Expose des API REST pour la gestion des clients.

### 5. Inventory Service (Port 8083)
- Gère les produits et les quantités en stock.
- Permet les opérations CRUD sur les produits.
- Vérifie la disponibilité d'un produit avant le traitement d'une commande.
- Met à jour les quantités en stock après une commande.

### 6. Order Service (Port 8082)
- Gère les commandes.
- Vérifie la disponibilité des produits auprès d'Inventory Service.
- Demande la réduction du stock lorsque la quantité est suffisante.
- Enregistre les commandes avec leur statut, par exemple `CONFIRMED`.

### 7. Replenishment Service (Port 8084)
- Gère les demandes de réapprovisionnement des produits.
- Permet de créer et de consulter les demandes.
- Suit leur état, par exemple `PENDING` ou `COMPLETED`.
- Permet de marquer une demande comme terminée.

## 3. Communication entre les microservices

### Exemple : traitement d'une commande

Lorsqu'un client passe une commande :

1. Postman envoie une requête HTTP POST à l'API Gateway.
2. L'API Gateway redirige la requête vers Order Service.
3. Order Service utilise **OpenFeign** pour communiquer avec Inventory Service et vérifier la disponibilité du produit.
4. Si le stock est suffisant, Order Service demande la réduction de la quantité disponible.
5. La commande est ensuite enregistrée dans la base de données d'Order Service avec le statut `CONFIRMED`.

Si le stock est insuffisant, la commande est rejetée.

## 4. Gestion des bases de données

Le projet utilise **H2 Database**, un système de gestion de base de données relationnelle léger, compatible avec Java et Spring Boot.

- Chaque microservice métier possède sa propre base de données.
- H2 est configuré en mode fichier (*File-Based Database*) et non en mémoire.
- Les données sont stockées localement sur le disque et restent disponibles après le redémarrage des applications.
- Spring Data JPA et Hibernate facilitent la gestion des données et la correspondance entre les entités Java et les tables relationnelles.

Les bases de données utilisées sont :
- `customerdb`
- `inventorydb`
- `orderdb`
- `replenishmentdb`

## 5. Technologies utilisées

- Java 21
- Spring Boot
- Spring Cloud
- Spring Cloud Gateway
- Netflix Eureka
- Spring Cloud Config
- OpenFeign
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- Postman

## 6. Tests et validation

Les API REST ont été testées avec Postman, notamment :

- Gestion des clients (opérations CRUD).
- Gestion des produits et des stocks.
- Création des commandes et vérification des stocks.
- Communication entre les microservices.
- Gestion des demandes de réapprovisionnement.
- Persistance des données après redémarrage des applications.

## 7. Avantages de l'architecture

- **Modularité :** chaque service possède une responsabilité métier spécifique.
- **Maintenabilité :** les services peuvent évoluer indépendamment.
- **Scalabilité :** chaque service peut être mis à l'échelle selon les besoins.
- **Découverte des services :** Eureka permet d'identifier dynamiquement les services disponibles.
- **Configuration centralisée :** Configuration Server simplifie la gestion des paramètres.
- **Persistance des données :** les bases H2 en mode fichier permettent de conserver les données localement.
