package com.radimyassine.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Application principale de l'API Gateway.
 * 
 * <p>
 * Ce composant sert de point d'entrée unique pour l'architecture microservices
 * TP-23.
 * Il route intelligemment les requêtes vers les microservices appropriés en
 * utilisant
 * la découverte de services via Consul.
 * </p>
 * 
 * <h2>Fonctionnalités principales :</h2>
 * <ul>
 * <li>Routage intelligent des requêtes vers les microservices</li>
 * <li>Load balancing automatique via Consul</li>
 * <li>Point d'entrée unique pour tous les clients</li>
 * <li>Filtrage et transformation des requêtes/réponses</li>
 * <li>Gestion centralisée de la sécurité (future implémentation)</li>
 * <li>Monitoring et logging des requêtes</li>
 * </ul>
 * 
 * <h2>Routes configurées :</h2>
 * <ul>
 * <li>/api/clients/** → service-client (port 8088)</li>
 * <li>/api/voitures/** → service-voiture (port 8082)</li>
 * </ul>
 * 
 * <h2>Configuration :</h2>
 * <ul>
 * <li>Port par défaut : 8888</li>
 * <li>Service Registry : Consul (localhost:8500)</li>
 * <li>Discovery : Activé pour la résolution des services</li>
 * </ul>
 * 
 * @author Radim Yassine
 * @version 1.0.0
 * @since 2026-01-01
 * @see org.springframework.cloud.client.discovery.EnableDiscoveryClient
 */
@SpringBootApplication
@EnableDiscoveryClient
public class GatewayApplication {

    /**
     * Point d'entrée principal de l'application.
     * 
     * @param args arguments de ligne de commande
     */
    public static void main(String[] args) {
        SpringApplication.run(GatewayApplication.class, args);
    }

}
