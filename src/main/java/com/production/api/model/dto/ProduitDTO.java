package com.production.api.model.dto;

import com.production.api.model.Client;
import com.production.api.model.CommentaireProduit;
import com.production.api.model.Lot;
import com.production.api.model.PoidsProduit;
import com.production.api.model.Silo;
import com.production.api.model.SiloTypeProduit;
import com.production.api.model.Station;
import com.production.api.model.StationLot;
import com.production.api.model.TypeProduit;
import com.production.api.model.Utilisateur;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.ArrayList;
import java.util.List;


@EqualsAndHashCode(callSuper = true)
@Data
public class ProduitDTO extends AbstractDTO {
    private Long id;
    private String nom;

    private String quantite;

    private String code;
    private String jourJulien;

    private Client client;

    private Utilisateur operateur;

    private Lot lot;

    private Silo silo;

    private TypeProduit typeProduit;

    private PoidsProduit poidsProduit;
    private Station station;
    private StationLot stationLot;
    private SiloTypeProduit siloTypeProduit;

    private String qualite;

    private Boolean fulmine;

    private Boolean conforme;

    private Boolean expedier;

    private Boolean arecycler;

    private Boolean encours;

    private String numero;

    private List<CommentaireProduit> commentaires= new ArrayList<>();

}
