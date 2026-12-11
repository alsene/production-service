package com.production.api.model.dto;

import lombok.Data;

@Data
public class StatusDTO {
    private Boolean residant;
    private Boolean etudiant;
    private Boolean visiteur;
    private Boolean travailleur;
    private Boolean citoyen;
}
