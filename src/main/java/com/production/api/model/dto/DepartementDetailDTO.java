package com.production.api.model.dto;

import com.production.api.model.Employe;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class DepartementDetailDTO extends AbstractDTO {
    private Long id;
    private String libelle;
    private String description;
    private String responsable;
}

