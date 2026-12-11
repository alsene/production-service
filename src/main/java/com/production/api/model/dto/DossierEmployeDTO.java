package com.production.api.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DossierEmployeDTO {
    private EmployeDTO employer;
    private AdresseDTO adresse;
    private InformationDTO information;
    private FormationDTO formation;
    private EmployeurDTO employeur;
}
