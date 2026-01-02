package com.radimyassine.client.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entité JPA représentant un client dans le système.
 * 
 * <p>
 * Cette classe modélise les informations d'un client et est mappée
 * à la table "clients" dans la base de données MySQL.
 * </p>
 * 
 * @author Radim Yassine
 * @version 1.0.0
 */
@Entity
@Table(name = "clients")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Client {

    /**
     * Identifiant unique du client (clé primaire).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nom de famille du client.
     */
    @Column(nullable = false, length = 100)
    private String nom;

    /**
     * Prénom du client.
     */
    @Column(nullable = false, length = 100)
    private String prenom;

    /**
     * Adresse email du client (unique).
     */
    @Column(nullable = false, unique = true, length = 150)
    private String email;

    /**
     * Numéro de téléphone du client.
     */
    @Column(length = 20)
    private String telephone;

}
