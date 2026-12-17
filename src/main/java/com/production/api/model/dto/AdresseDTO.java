package com.production.api.model.dto;

import lombok.Data;

@Data
public class AdresseDTO {
    private String numero;
    private String rue;
    private String ville;
    private String province;
    private String pays;
    private String codePostale;
}
