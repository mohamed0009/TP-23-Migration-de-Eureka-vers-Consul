package com.radimyassine.client.controller;

import com.radimyassine.client.entity.Client;
import com.radimyassine.client.service.ClientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST pour la gestion des clients.
 * 
 * <p>
 * Expose les endpoints API pour les opérations CRUD sur les clients.
 * Tous les endpoints sont préfixés par /api/clients.
 * </p>
 * 
 * @author Radim Yassine
 * @version 1.0.0
 */
@RestController
@RequestMapping("/api/clients")
@RequiredArgsConstructor
@Slf4j
public class ClientController {

    private final ClientService clientService;

    /**
     * Récupère la liste de tous les clients.
     * 
     * @return ResponseEntity contenant la liste des clients
     */
    @GetMapping
    public ResponseEntity<List<Client>> getAllClients() {
        log.info("GET /api/clients - Récupération de tous les clients");
        List<Client> clients = clientService.getAllClients();
        return ResponseEntity.ok(clients);
    }

    /**
     * Récupère un client par son identifiant.
     * 
     * @param id l'identifiant du client
     * @return ResponseEntity contenant le client ou 404 si non trouvé
     */
    @GetMapping("/{id}")
    public ResponseEntity<Client> getClientById(@PathVariable Long id) {
        log.info("GET /api/clients/{} - Récupération du client", id);
        return clientService.getClientById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Récupère un client par son email.
     * 
     * @param email l'adresse email du client
     * @return ResponseEntity contenant le client ou 404 si non trouvé
     */
    @GetMapping("/email/{email}")
    public ResponseEntity<Client> getClientByEmail(@PathVariable String email) {
        log.info("GET /api/clients/email/{} - Récupération du client", email);
        return clientService.getClientByEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Crée un nouveau client.
     * 
     * @param client les informations du client à créer
     * @return ResponseEntity contenant le client créé avec le statut 201
     */
    @PostMapping
    public ResponseEntity<Client> createClient(@RequestBody Client client) {
        log.info("POST /api/clients - Création d'un nouveau client");
        try {
            Client createdClient = clientService.createClient(client);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdClient);
        } catch (IllegalArgumentException e) {
            log.error("Erreur lors de la création du client: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Met à jour un client existant.
     * 
     * @param id            l'identifiant du client à mettre à jour
     * @param clientDetails les nouvelles informations du client
     * @return ResponseEntity contenant le client mis à jour ou 404 si non trouvé
     */
    @PutMapping("/{id}")
    public ResponseEntity<Client> updateClient(@PathVariable Long id, @RequestBody Client clientDetails) {
        log.info("PUT /api/clients/{} - Mise à jour du client", id);
        try {
            Client updatedClient = clientService.updateClient(id, clientDetails);
            return ResponseEntity.ok(updatedClient);
        } catch (IllegalArgumentException e) {
            log.error("Erreur lors de la mise à jour du client: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Supprime un client par son identifiant.
     * 
     * @param id l'identifiant du client à supprimer
     * @return ResponseEntity avec le statut 204 si succès, 404 si non trouvé
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClient(@PathVariable Long id) {
        log.info("DELETE /api/clients/{} - Suppression du client", id);
        try {
            clientService.deleteClient(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.error("Erreur lors de la suppression du client: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

}
