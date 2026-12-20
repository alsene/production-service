package com.production.api.model.dto;

import lombok.Data;


@Data
public class DepartementsEmpployesDTO {
    private String libelle;
    private String description;
    private String responsable;
    private String nbrEmployes;
    private String nbrActifs;
}

