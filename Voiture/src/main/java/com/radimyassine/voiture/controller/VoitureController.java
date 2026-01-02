package com.radimyassine.voiture.controller;

import com.radimyassine.voiture.entity.Voiture;
import com.radimyassine.voiture.service.VoitureService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST pour la gestion des véhicules.
 * 
 * <p>
 * Expose les endpoints API pour les opérations CRUD sur les véhicules.
 * Tous les endpoints sont préfixés par /api/voitures.
 * </p>
 * 
 * @author Radim Yassine
 * @version 1.0.0
 */
@RestController
@RequestMapping("/api/voitures")
@RequiredArgsConstructor
@Slf4j
public class VoitureController {

    private final VoitureService voitureService;

    /**
     * Récupère la liste de toutes les voitures.
     * 
     * @return ResponseEntity contenant la liste des voitures
     */
    @GetMapping
    public ResponseEntity<List<Voiture>> getAllVoitures() {
        log.info("GET /api/voitures - Récupération de toutes les voitures");
        List<Voiture> voitures = voitureService.getAllVoitures();
        return ResponseEntity.ok(voitures);
    }

    /**
     * Récupère une voiture par son identifiant.
     * 
     * @param id l'identifiant de la voiture
     * @return ResponseEntity contenant la voiture ou 404 si non trouvée
     */
    @GetMapping("/{id}")
    public ResponseEntity<Voiture> getVoitureById(@PathVariable Long id) {
        log.info("GET /api/voitures/{} - Récupération de la voiture", id);
        return voitureService.getVoitureById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Récupère toutes les voitures d'un client spécifique.
     * 
     * @param clientId l'identifiant du client
     * @return ResponseEntity contenant la liste des voitures du client
     */
    @GetMapping("/client/{clientId}")
    public ResponseEntity<List<Voiture>> getVoituresByClientId(@PathVariable Long clientId) {
        log.info("GET /api/voitures/client/{} - Récupération des voitures du client", clientId);
        List<Voiture> voitures = voitureService.getVoituresByClientId(clientId);
        return ResponseEntity.ok(voitures);
    }

    /**
     * Récupère une voiture par son matricule.
     * 
     * @param matricule le numéro de matriculation
     * @return ResponseEntity contenant la voiture ou 404 si non trouvée
     */
    @GetMapping("/matricule/{matricule}")
    public ResponseEntity<Voiture> getVoitureByMatricule(@PathVariable String matricule) {
        log.info("GET /api/voitures/matricule/{} - Récupération de la voiture", matricule);
        return voitureService.getVoitureByMatricule(matricule)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Crée une nouvelle voiture.
     * 
     * @param voiture les informations de la voiture à créer
     * @return ResponseEntity contenant la voiture créée avec le statut 201
     */
    @PostMapping
    public ResponseEntity<Voiture> createVoiture(@RequestBody Voiture voiture) {
        log.info("POST /api/voitures - Création d'une nouvelle voiture");
        try {
            Voiture createdVoiture = voitureService.createVoiture(voiture);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdVoiture);
        } catch (IllegalArgumentException e) {
            log.error("Erreur lors de la création de la voiture: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Met à jour une voiture existante.
     * 
     * @param id             l'identifiant de la voiture à mettre à jour
     * @param voitureDetails les nouvelles informations de la voiture
     * @return ResponseEntity contenant la voiture mise à jour ou 404 si non trouvée
     */
    @PutMapping("/{id}")
    public ResponseEntity<Voiture> updateVoiture(@PathVariable Long id, @RequestBody Voiture voitureDetails) {
        log.info("PUT /api/voitures/{} - Mise à jour de la voiture", id);
        try {
            Voiture updatedVoiture = voitureService.updateVoiture(id, voitureDetails);
            return ResponseEntity.ok(updatedVoiture);
        } catch (IllegalArgumentException e) {
            log.error("Erreur lors de la mise à jour de la voiture: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Supprime une voiture par son identifiant.
     * 
     * @param id l'identifiant de la voiture à supprimer
     * @return ResponseEntity avec le statut 204 si succès, 404 si non trouvée
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVoiture(@PathVariable Long id) {
        log.info("DELETE /api/voitures/{} - Suppression de la voiture", id);
        try {
            voitureService.deleteVoiture(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.error("Erreur lors de la suppression de la voiture: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

}
