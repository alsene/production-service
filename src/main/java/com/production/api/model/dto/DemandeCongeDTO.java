package com.production.api.model.dto;

import com.production.api.model.Employe;
import jakarta.persistence.Column;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@EqualsAndHashCode(callSuper = true)
@Data
public class DemandeCongeDTO extends AbstractDTO {
    private Long id;
    private Employe employe;
    private String motif;
    private LocalDate dateDemande;
    private String nombreJours;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String status;
    private String typeConge;
}

