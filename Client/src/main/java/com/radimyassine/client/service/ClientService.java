package com.radimyassine.client.service;

import com.radimyassine.client.entity.Client;
import com.radimyassine.client.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service métier pour la gestion des clients.
 * 
 * <p>
 * Cette classe contient la logique métier pour toutes les opérations
 * relatives aux clients (création, lecture, mise à jour, suppression).
 * </p>
 * 
 * @author Radim Yassine
 * @version 1.0.0
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ClientService {

    private final ClientRepository clientRepository;

    /**
     * Récupère tous les clients.
     * 
     * @return liste de tous les clients
     */
    @Transactional(readOnly = true)
    public List<Client> getAllClients() {
        log.info("Récupération de tous les clients");
        return clientRepository.findAll();
    }

    /**
     * Récupère un client par son identifiant.
     * 
     * @param id l'identifiant du client
     * @return un Optional contenant le client si trouvé
     */
    @Transactional(readOnly = true)
    public Optional<Client> getClientById(Long id) {
        log.info("Récupération du client avec l'ID: {}", id);
        return clientRepository.findById(id);
    }

    /**
     * Récupère un client par son email.
     * 
     * @param email l'adresse email du client
     * @return un Optional contenant le client si trouvé
     */
    @Transactional(readOnly = true)
    public Optional<Client> getClientByEmail(String email) {
        log.info("Récupération du client avec l'email: {}", email);
        return clientRepository.findByEmail(email);
    }

    /**
     * Crée un nouveau client.
     * 
     * @param client le client à créer
     * @return le client créé avec son ID généré
     * @throws IllegalArgumentException si un client avec le même email existe déjà
     */
    public Client createClient(Client client) {
        log.info("Création d'un nouveau client: {}", client.getEmail());

        if (clientRepository.existsByEmail(client.getEmail())) {
            log.error("Un client avec l'email {} existe déjà", client.getEmail());
            throw new IllegalArgumentException("Un client avec cet email existe déjà");
        }

        Client savedClient = clientRepository.save(client);
        log.info("Client créé avec succès avec l'ID: {}", savedClient.getId());
        return savedClient;
    }

    /**
     * Met à jour un client existant.
     * 
     * @param id            l'identifiant du client à mettre à jour
     * @param clientDetails les nouvelles informations du client
     * @return le client mis à jour
     * @throws IllegalArgumentException si le client n'existe pas
     */
    public Client updateClient(Long id, Client clientDetails) {
        log.info("Mise à jour du client avec l'ID: {}", id);

        Client client = clientRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Client non trouvé avec l'ID: {}", id);
                    return new IllegalArgumentException("Client non trouvé avec l'ID: " + id);
                });

        client.setNom(clientDetails.getNom());
        client.setPrenom(clientDetails.getPrenom());
        client.setEmail(clientDetails.getEmail());
        client.setTelephone(clientDetails.getTelephone());

        Client updatedClient = clientRepository.save(client);
        log.info("Client mis à jour avec succès: {}", updatedClient.getId());
        return updatedClient;
    }

    /**
     * Supprime un client par son identifiant.
     * 
     * @param id l'identifiant du client à supprimer
     * @throws IllegalArgumentException si le client n'existe pas
     */
    public void deleteClient(Long id) {
        log.info("Suppression du client avec l'ID: {}", id);

        if (!clientRepository.existsById(id)) {
            log.error("Client non trouvé avec l'ID: {}", id);
            throw new IllegalArgumentException("Client non trouvé avec l'ID: " + id);
        }

        clientRepository.deleteById(id);
        log.info("Client supprimé avec succès: {}", id);
    }

}
