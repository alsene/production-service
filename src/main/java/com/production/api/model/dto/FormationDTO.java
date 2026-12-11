package com.production.api.model.dto;

import lombok.Data;

@Data
public class FormationDTO {
    private String cv;
    private String cvFile;
    private EtudeDTO etude;
    private DiplomeDTO diplome;

}
