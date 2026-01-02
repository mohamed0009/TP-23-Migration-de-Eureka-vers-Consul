package com.radimyassine.client.repository;

import com.radimyassine.client.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository Spring Data JPA pour l'entité Client.
 * 
 * <p>
 * Interface fournissant les opérations CRUD de base ainsi que
 * des méthodes de requête personnalisées pour l'entité Client.
 * </p>
 * 
 * @author Radim Yassine
 * @version 1.0.0
 */
@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    /**
     * Recherche un client par son adresse email.
     * 
     * @param email l'adresse email du client
     * @return un Optional contenant le client si trouvé
     */
    Optional<Client> findByEmail(String email);

    /**
     * Vérifie si un client existe avec l'email donné.
     * 
     * @param email l'adresse email à vérifier
     * @return true si un client existe avec cet email
     */
    boolean existsByEmail(String email);

}
