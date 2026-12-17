package com.production.api.model.dto;

import com.production.api.model.Departement;
import com.production.api.model.Diplome;
import com.production.api.model.Employeur;
import com.production.api.model.Etude;
import com.production.api.model.Role;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class EmployeDTO extends AbstractDTO {
    private Long id;
    private String numero;
    private String nom;
    private String prenom;
    private String email;
    private String dateNaissance;
    private String dateEmbauche;
    private String soldeConges;
    private String responsable;
    private String telephone;
    private String numeroRue;
    private String rue;
    private String ville;
    private String province;
    private String pays;
    private String codePostale;
    private Boolean residant;
    private Boolean etudiant;
    private Boolean visiteur;
    private Boolean travailleur;
    private Boolean citoyen;
    private Boolean passport;
    private Boolean carteResident;
    private Boolean permisTravail;
    private String piece;
    private String cv;
    private String cvData;
    private Etude etude;
    private Diplome diplome;
    private Employeur employeur;
    private Departement departement;
    private Role role;
    private String status;
    private String typeContrat;
    private Boolean manager;
}

