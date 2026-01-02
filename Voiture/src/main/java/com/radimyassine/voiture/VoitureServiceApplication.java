package com.radimyassine.voiture;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Application principale du microservice Voiture.
 * 
 * <p>
 * Ce microservice gère l'ensemble des opérations CRUD relatives aux véhicules
 * dans l'architecture microservices TP-23. Il s'enregistre automatiquement
 * auprès du service registry Consul pour permettre la découverte de services.
 * </p>
 * 
 * <h2>Fonctionnalités principales :</h2>
 * <ul>
 * <li>Gestion complète des véhicules (création, lecture, mise à jour,
 * suppression)</li>
 * <li>Association des véhicules avec les clients</li>
 * <li>Enregistrement automatique dans Consul</li>
 * <li>Health checks périodiques via Spring Boot Actuator</li>
 * <li>Persistance des données dans MySQL (Micro_VoitureDB)</li>
 * <li>Exposition d'une API REST pour la communication inter-services</li>
 * </ul>
 * 
 * <h2>Configuration :</h2>
 * <ul>
 * <li>Port par défaut : 8082</li>
 * <li>Base de données : MySQL (Micro_VoitureDB)</li>
 * <li>Service Registry : Consul (localhost:8500)</li>
 * </ul>
 * 
 * @author Radim Yassine
 * @version 1.0.0
 * @since 2026-01-01
 * @see org.springframework.cloud.client.discovery.EnableDiscoveryClient
 */
@SpringBootApplication
@EnableDiscoveryClient
public class VoitureServiceApplication {

    /**
     * Point d'entrée principal de l'application.
     * 
     * @param args arguments de ligne de commande
     */
    public static void main(String[] args) {
        SpringApplication.run(VoitureServiceApplication.class, args);
    }

}
