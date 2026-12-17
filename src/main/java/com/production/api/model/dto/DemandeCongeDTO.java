package com.production.api.model.dto;

import com.production.api.model.Employe;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@EqualsAndHashCode(callSuper = true)
@Data
public class DemandeCongeDTO extends AbstractDTO {
    private Long id;
    private Employe employe;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    private String motif;

    private String status;
}

