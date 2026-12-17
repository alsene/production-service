package com.production.api.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "employe")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Employe extends AbstractEntity{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero", length = 36)
    private String numero;

    @Column(name = "nom", length = 36)
    private String nom;

    @Column(name = "prenom")
    private String prenom;

    @Column(name = "email")
    private String email;

    @Column(name = "date_naissance")
    private String dateNaissance;

    @Column(name = "date_embauche")
    private String dateEmbauche;

    @Column(name = "responsable")
    private String responsable;

    @Column(name = "manager", columnDefinition = "boolean default false", nullable = false)
    private Boolean manager;

    @Column(name = "solde_conges")
    private String soldeConges; // Solde annuel par défaut

    @Column(name = "telephone")
    private String telephone;

    @Column(name = "status", length = 20)
    private String status;

    @Column(name = "type_contrat", length = 20)
    private String typeContrat;

    @Column(name = "numero-rue", nullable = false)
    private String numeroRue;

    @Column(name = "rue", nullable = false)
    private String rue;

    @Column(name = "ville", nullable = false)
    private String ville;

    @Column(name = "province", nullable = false)
    private String province;

    @Column(name = "pays", nullable = false)
    private String pays;

    @Column(name = "code_postale", length = 10, nullable = false)
    private String codePostale;
    //Status
    @Column(name = "residant", columnDefinition = "boolean default false", nullable = false)
    private Boolean residant;

    @Column(name = "etudiant", columnDefinition = "boolean default false", nullable = false)
    private Boolean etudiant;

    @Column(name = "visiteur", columnDefinition = "boolean default false", nullable = false)
    private Boolean visiteur;

    @Column(name = "travailleur", columnDefinition = "boolean default false", nullable = false)
    private Boolean travailleur;

    @Column(name = "citoyen", columnDefinition = "boolean default false", nullable = false)
    private Boolean citoyen;

    //Piece
    @Column(name = "passport", columnDefinition = "boolean default false", nullable = false)
    private Boolean passport;

    @Column(name = "carteResident", columnDefinition = "boolean default false", nullable = false)
    private Boolean carteResident;

    @Column(name = "permisTravail", columnDefinition = "boolean default false", nullable = false)
    private Boolean permisTravail;

    @Column(name = "piece")
    private String piece;

    @Column(name = "cv")
    private String cv;

    @Column(name = "cvdata")
    private String cvData;

    //Etude
    @ManyToOne
    @JoinColumn(name = "etude_id"/*, nullable = false*/)
    private Etude etude;

    @ManyToOne
    @JoinColumn(name = "diplome_id"/*, nullable = false*/)
    private Diplome diplome;

    @ManyToOne
    @JoinColumn(name = "employeur_id"/*, nullable = false*/)
    private Employeur employeur;

    @ManyToOne
    @JoinColumn(name = "departement_id"/*, nullable = false*/)
    private Departement departement;

    @ManyToOne
    @JoinColumn(name = "role_id"/*, nullable = false*/)
    private Role role;

}
