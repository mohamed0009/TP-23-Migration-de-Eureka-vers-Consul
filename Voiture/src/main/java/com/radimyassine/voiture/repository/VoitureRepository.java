package com.radimyassine.voiture.repository;

import com.radimyassine.voiture.entity.Voiture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository Spring Data JPA pour l'entité Voiture.
 * 
 * <p>
 * Interface fournissant les opérations CRUD de base ainsi que
 * des méthodes de requête personnalisées pour l'entité Voiture.
 * </p>
 * 
 * @author Radim Yassine
 * @version 1.0.0
 */
@Repository
public interface VoitureRepository extends JpaRepository<Voiture, Long> {

    /**
     * Recherche toutes les voitures d'un client spécifique.
     * 
     * @param clientId l'identifiant du client
     * @return liste des voitures du client
     */
    List<Voiture> findByClientId(Long clientId);

    /**
     * Recherche une voiture par son matricule.
     * 
     * @param matricule le numéro de matriculation
     * @return un Optional contenant la voiture si trouvée
     */
    Optional<Voiture> findByMatricule(String matricule);

    /**
     * Vérifie si une voiture existe avec le matricule donné.
     * 
     * @param matricule le numéro de matriculation à vérifier
     * @return true si une voiture existe avec ce matricule
     */
    boolean existsByMatricule(String matricule);

}
