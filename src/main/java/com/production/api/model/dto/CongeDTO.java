package com.production.api.model.dto;

import com.production.api.util.TypeConge;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

@EqualsAndHashCode(callSuper = true)
@Data
public class CongeDTO extends AbstractDTO {
    private Long id;
    private TypeConge typeConge;
    private Date dateDebut;
    private Date dateFin;
}

