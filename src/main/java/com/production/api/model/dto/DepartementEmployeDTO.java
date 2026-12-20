package com.production.api.model.dto;

import com.production.api.model.Departement;
import com.production.api.model.Employe;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class DepartementEmployeDTO extends AbstractDTO {
    private Long id;
    private Departement departement;
    private Employe employe;
    private Boolean responsable;
}

