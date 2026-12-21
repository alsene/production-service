package com.production.api.model.dto;

import com.production.api.model.CommentaireProduit;
import com.production.api.model.Employe;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;


@Data
public class DepartementsEmpployesDTO {
    private List<Employe> employes= new ArrayList<>();
    private String libelle;
    private String description;
    private String responsable;
    private String nbrEmployes;
    private String nbrActifs;
    private String nbrEnConge;
    private String nbrEnTeleTravail;
}

