package com.radimyassine.voiture.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entité JPA représentant un véhicule dans le système.
 * 
 * <p>
 * Cette classe modélise les informations d'un véhicule et est mappée
 * à la table "voitures" dans la base de données MySQL.
 * </p>
 * 
 * @author Radim Yassine
 * @version 1.0.0
 */
@Entity
@Table(name = "voitures")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Voiture {

    /**
     * Identifiant unique du véhicule (clé primaire).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Marque du véhicule (ex: Renault, Peugeot, Mercedes).
     */
    @Column(nullable = false, length = 100)
    private String marque;

    /**
     * Modèle du véhicule (ex: Clio, 208, Classe A).
     */
    @Column(nullable = false, length = 100)
    private String modele;

    /**
     * Numéro de matriculation du véhicule (unique).
     */
    @Column(nullable = false, unique = true, length = 50)
    private String matricule;

    /**
     * Identifiant du client propriétaire du véhicule.
     * Référence au service Client via l'ID.
     */
    @Column(name = "client_id")
    private Long clientId;

}
