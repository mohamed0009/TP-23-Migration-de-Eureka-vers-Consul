# 🚀 TP-23 - Plateforme Microservices avec Consul

[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.0-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Spring Cloud](https://img.shields.io/badge/Spring%20Cloud-2023.0.0-blue.svg)](https://spring.io/projects/spring-cloud)
[![Consul](https://img.shields.io/badge/Consul-1.17-red.svg)](https://www.consul.io/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-orange.svg)](https://www.mysql.com/)
[![Docker](https://img.shields.io/badge/Docker-Compose-blue.svg)](https://docs.docker.com/compose/)

## 📋 Description

**TP-23** est une plateforme de microservices moderne et distribuée, conçue pour la gestion de clients et de véhicules. Le projet implémente une architecture microservices complète basée sur **Spring Boot** et **Spring Cloud**, avec découverte de services via **HashiCorp Consul**.

Cette architecture démontre les meilleures pratiques en matière de :
- 🔍 **Service Discovery** avec Consul
- 🌐 **API Gateway** pour le routage intelligent
- 🗄️ **Persistance distribuée** avec MySQL
- 🐳 **Conteneurisation** avec Docker
- 📊 **Monitoring** avec Spring Boot Actuator
- 🔄 **Communication inter-services** via REST

## 🏗️ Architecture

Le projet est composé de **4 composants principaux** :

```
┌─────────────────────────────────────────────────────────────┐
│                         Consul                              │
│                   (Service Registry)                        │
│                    Port: 8500                               │
└─────────────────────────────────────────────────────────────┘
                            ▲
                            │
        ┌───────────────────┼───────────────────┐
        │                   │                   │
┌───────▼────────┐  ┌──────▼───────┐  ┌────────▼──────┐
│    Gateway     │  │   Service    │  │   Service     │
│   (Port 8888)  │  │    Client    │  │   Voiture     │
│                │  │  (Port 8088) │  │  (Port 8082)  │
└────────────────┘  └──────┬───────┘  └───────┬───────┘
                           │                  │
                    ┌──────▼──────────────────▼──────┐
                    │          MySQL                 │
                    │  ClientDB    │    VoitureDB    │
                    │        (Port 3309)             │
                    └────────────────────────────────┘
```

### 🔧 Microservices

#### 1. **Service Client** (`service-client`)
- **Port** : 8088
- **Base de données** : Micro_ClientDB
- **Responsabilité** : Gestion complète des clients (CRUD)
- **Endpoints** :
  - `GET /api/clients` - Liste tous les clients
  - `GET /api/clients/{id}` - Récupère un client par ID
  - `POST /api/clients` - Crée un nouveau client
  - `PUT /api/clients/{id}` - Met à jour un client
  - `DELETE /api/clients/{id}` - Supprime un client

#### 2. **Service Voiture** (`service-voiture`)
- **Port** : 8082
- **Base de données** : Micro_VoitureDB
- **Responsabilité** : Gestion des véhicules et association avec les clients
- **Endpoints** :
  - `GET /api/voitures` - Liste toutes les voitures
  - `GET /api/voitures/{id}` - Récupère une voiture par ID
  - `GET /api/voitures/client/{clientId}` - Liste les voitures d'un client
  - `POST /api/voitures` - Crée une nouvelle voiture
  - `PUT /api/voitures/{id}` - Met à jour une voiture
  - `DELETE /api/voitures/{id}` - Supprime une voiture

#### 3. **Gateway** (`gateway`)
- **Port** : 8888
- **Responsabilité** : Point d'entrée unique, routage intelligent vers les microservices
- **Routes** :
  - `/api/clients/**` → Service Client
  - `/api/voitures/**` → Service Voiture

#### 4. **Consul**
- **Port UI** : 8500
- **Responsabilité** : Découverte de services, health checks, configuration centralisée
- **Interface** : http://localhost:8500/ui

## 🛠️ Stack Technique

| Technologie | Version | Usage |
|-------------|---------|-------|
| **Java** | 17+ | Langage de programmation |
| **Spring Boot** | 3.2.0 | Framework applicatif |
| **Spring Cloud** | 2023.0.0 | Microservices patterns |
| **Spring Cloud Consul** | - | Service discovery |
| **Spring Cloud Gateway** | - | API Gateway |
| **Spring Data JPA** | - | Couche de persistance |
| **Hibernate** | - | ORM |
| **MySQL** | 8.0 | Base de données relationnelle |
| **Consul** | 1.17 | Service registry & discovery |
| **Docker** | - | Conteneurisation |
| **Docker Compose** | - | Orchestration multi-conteneurs |
| **Lombok** | - | Réduction du boilerplate |
| **Maven** | 3.8+ | Gestion de dépendances |

## 🚀 Démarrage Rapide

### Prérequis

- **Java 17+** installé
- **Maven 3.8+** installé
- **Docker** et **Docker Compose** installés
- **Git** pour cloner le projet

### Installation

1. **Cloner le repository**
```bash
git clone <repository-url>
cd tp-23-main
```

2. **Construire les images Docker**
```bash
docker-compose build
```

3. **Démarrer tous les services**
```bash
docker-compose up -d
```

4. **Vérifier le statut des services**
```bash
docker-compose ps
```

### Vérification

1. **Consul UI** : http://localhost:8500
   - Vérifiez que les 3 services sont enregistrés et "healthy"

2. **Tester le Service Client via Gateway**
```bash
# Créer un client
curl -X POST http://localhost:8888/api/clients \
  -H "Content-Type: application/json" \
  -d '{"nom":"Yassine","prenom":"Radim","email":"radim@example.com","telephone":"0612345678"}'

# Lister les clients
curl http://localhost:8888/api/clients
```

3. **Tester le Service Voiture via Gateway**
```bash
# Créer une voiture
curl -X POST http://localhost:8888/api/voitures \
  -H "Content-Type: application/json" \
  -d '{"marque":"Renault","modele":"Clio","matricule":"ABC-123-XY","clientId":1}'

# Lister les voitures
curl http://localhost:8888/api/voitures
```

## 📦 Structure du Projet

```
tp-23-main/
├── Client/                          # Microservice de gestion des clients
│   ├── src/
│   │   └── main/
│   │       ├── java/com/radimyassine/client/
│   │       │   ├── ClientServiceApplication.java
│   │       │   ├── controller/
│   │       │   ├── service/
│   │       │   ├── repository/
│   │       │   └── entity/
│   │       └── resources/
│   │           └── application.yml
│   ├── Dockerfile
│   └── pom.xml
├── Voiture/                         # Microservice de gestion des véhicules
│   ├── src/
│   │   └── main/
│   │       ├── java/com/radimyassine/voiture/
│   │       │   ├── VoitureServiceApplication.java
│   │       │   ├── controller/
│   │       │   ├── service/
│   │       │   ├── repository/
│   │       │   └── entity/
│   │       └── resources/
│   │           └── application.yml
│   ├── Dockerfile
│   └── pom.xml
├── Gateway/                         # API Gateway
│   ├── src/
│   │   └── main/
│   │       ├── java/com/radimyassine/gateway/
│   │       │   └── GatewayApplication.java
│   │       └── resources/
│   │           └── application.yml
│   ├── Dockerfile
│   └── pom.xml
├── configs/                         # Configurations externes
│   ├── gateway-application.yml
│   └── service-client-application.yml
├── docs/                            # Documentation et captures
├── docker-compose.yml               # Orchestration Docker
├── MIGRATION-GUIDE.md              # Guide de migration Eureka → Consul
└── README.md                        # Ce fichier
```

## 🔧 Développement Local

### Compiler un service individuellement

```bash
cd Client
mvn clean package -DskipTests
```

### Exécuter un service en local (sans Docker)

```bash
# Démarrer Consul en mode dev
consul agent -dev

# Démarrer MySQL
docker run -d -p 3309:3306 \
  -e MYSQL_ROOT_PASSWORD=root \
  -e MYSQL_DATABASE=Micro_ClientDB \
  mysql:8.0

# Lancer le service
cd Client
mvn spring-boot:run
```

### Logs et Debugging

```bash
# Voir les logs de tous les services
docker-compose logs -f

# Logs d'un service spécifique
docker-compose logs -f service-client

# Redémarrer un service
docker-compose restart service-client
```

## 🛑 Arrêt des Services

```bash
# Arrêter tous les services
docker-compose down

# Arrêter et supprimer les volumes (données)
docker-compose down -v
```

## 📊 Monitoring et Health Checks

Chaque microservice expose des endpoints **Actuator** pour le monitoring :

- **Health** : `http://localhost:{port}/actuator/health`
- **Info** : `http://localhost:{port}/actuator/info`
- **Metrics** : `http://localhost:{port}/actuator/metrics`

Consul effectue des health checks automatiques toutes les 10 secondes.

## 🔄 Migration Eureka → Consul

Ce projet a été migré d'**Eureka** vers **Consul** pour bénéficier de :
- ✅ Health checks plus robustes (HTTP, TCP, TTL)
- ✅ Configuration centralisée
- ✅ Service mesh capabilities
- ✅ Interface UI plus moderne
- ✅ Support multi-datacenter

Consultez [MIGRATION-GUIDE.md](MIGRATION-GUIDE.md) pour les détails de la migration.

## 🤝 Contribution

Les contributions sont les bienvenues ! Pour contribuer :

1. Fork le projet
2. Créez une branche feature (`git checkout -b feature/AmazingFeature`)
3. Committez vos changements (`git commit -m 'Add some AmazingFeature'`)
4. Push vers la branche (`git push origin feature/AmazingFeature`)
5. Ouvrez une Pull Request

## 📝 Bonnes Pratiques Implémentées

- ✅ **Architecture hexagonale** (Controller → Service → Repository)
- ✅ **Séparation des préoccupations** (SoC)
- ✅ **Injection de dépendances** avec Spring
- ✅ **Configuration externalisée** (application.yml)
- ✅ **Health checks** automatiques
- ✅ **Logging structuré**
- ✅ **Gestion des erreurs** centralisée
- ✅ **Documentation API** (commentaires JavaDoc)
- ✅ **Conteneurisation** multi-stage builds

## 📄 Licence

Ce projet est développé dans un cadre éducatif.

## 👨‍💻 Auteur

**Radim Yassine**

---

*Développé avec ❤️ en utilisant Spring Boot et Consul*"# TP-23-Migration-de-Eureka-vers-Consul" 
