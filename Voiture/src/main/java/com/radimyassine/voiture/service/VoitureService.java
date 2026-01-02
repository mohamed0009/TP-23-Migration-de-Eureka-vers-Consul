package com.radimyassine.voiture.service;

import com.radimyassine.voiture.entity.Voiture;
import com.radimyassine.voiture.repository.VoitureRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service métier pour la gestion des véhicules.
 * 
 * <p>
 * Cette classe contient la logique métier pour toutes les opérations
 * relatives aux véhicules (création, lecture, mise à jour, suppression).
 * </p>
 * 
 * @author Radim Yassine
 * @version 1.0.0
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class VoitureService {

    private final VoitureRepository voitureRepository;

    /**
     * Récupère toutes les voitures.
     * 
     * @return liste de toutes les voitures
     */
    @Transactional(readOnly = true)
    public List<Voiture> getAllVoitures() {
        log.info("Récupération de toutes les voitures");
        return voitureRepository.findAll();
    }

    /**
     * Récupère une voiture par son identifiant.
     * 
     * @param id l'identifiant de la voiture
     * @return un Optional contenant la voiture si trouvée
     */
    @Transactional(readOnly = true)
    public Optional<Voiture> getVoitureById(Long id) {
        log.info("Récupération de la voiture avec l'ID: {}", id);
        return voitureRepository.findById(id);
    }

    /**
     * Récupère toutes les voitures d'un client.
     * 
     * @param clientId l'identifiant du client
     * @return liste des voitures du client
     */
    @Transactional(readOnly = true)
    public List<Voiture> getVoituresByClientId(Long clientId) {
        log.info("Récupération des voitures du client: {}", clientId);
        return voitureRepository.findByClientId(clientId);
    }

    /**
     * Récupère une voiture par son matricule.
     * 
     * @param matricule le numéro de matriculation
     * @return un Optional contenant la voiture si trouvée
     */
    @Transactional(readOnly = true)
    public Optional<Voiture> getVoitureByMatricule(String matricule) {
        log.info("Récupération de la voiture avec le matricule: {}", matricule);
        return voitureRepository.findByMatricule(matricule);
    }

    /**
     * Crée une nouvelle voiture.
     * 
     * @param voiture la voiture à créer
     * @return la voiture créée avec son ID généré
     * @throws IllegalArgumentException si une voiture avec le même matricule existe
     *                                  déjà
     */
    public Voiture createVoiture(Voiture voiture) {
        log.info("Création d'une nouvelle voiture: {}", voiture.getMatricule());

        if (voitureRepository.existsByMatricule(voiture.getMatricule())) {
            log.error("Une voiture avec le matricule {} existe déjà", voiture.getMatricule());
            throw new IllegalArgumentException("Une voiture avec ce matricule existe déjà");
        }

        Voiture savedVoiture = voitureRepository.save(voiture);
        log.info("Voiture créée avec succès avec l'ID: {}", savedVoiture.getId());
        return savedVoiture;
    }

    /**
     * Met à jour une voiture existante.
     * 
     * @param id             l'identifiant de la voiture à mettre à jour
     * @param voitureDetails les nouvelles informations de la voiture
     * @return la voiture mise à jour
     * @throws IllegalArgumentException si la voiture n'existe pas
     */
    public Voiture updateVoiture(Long id, Voiture voitureDetails) {
        log.info("Mise à jour de la voiture avec l'ID: {}", id);

        Voiture voiture = voitureRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Voiture non trouvée avec l'ID: {}", id);
                    return new IllegalArgumentException("Voiture non trouvée avec l'ID: " + id);
                });

        voiture.setMarque(voitureDetails.getMarque());
        voiture.setModele(voitureDetails.getModele());
        voiture.setMatricule(voitureDetails.getMatricule());
        voiture.setClientId(voitureDetails.getClientId());

        Voiture updatedVoiture = voitureRepository.save(voiture);
        log.info("Voiture mise à jour avec succès: {}", updatedVoiture.getId());
        return updatedVoiture;
    }

    /**
     * Supprime une voiture par son identifiant.
     * 
     * @param id l'identifiant de la voiture à supprimer
     * @throws IllegalArgumentException si la voiture n'existe pas
     */
    public void deleteVoiture(Long id) {
        log.info("Suppression de la voiture avec l'ID: {}", id);

        if (!voitureRepository.existsById(id)) {
            log.error("Voiture non trouvée avec l'ID: {}", id);
            throw new IllegalArgumentException("Voiture non trouvée avec l'ID: " + id);
        }

        voitureRepository.deleteById(id);
        log.info("Voiture supprimée avec succès: {}", id);
    }

}
