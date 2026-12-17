package com.production.api.model.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;


@EqualsAndHashCode(callSuper = true)
@Data
public class ProfilDTO extends AbstractDTO {
    private Long id;
    private String libelle;
    private String typeProfil;
    private String description;

}
