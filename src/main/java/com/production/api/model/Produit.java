package com.production.api.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.production.api.util.Qualite;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "produit")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Produit extends AbstractEntity{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "nom", length = 36, nullable = false)
    private String nom;

    @Column(name = "quantite"/*, nullable = false*/)
    private BigDecimal quantite;

    @Column(name = "code", length = 20)
    private String code;

    @Column(name = "jour_julien", length = 3)
    private String jourJulien;

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @ManyToOne
    @JoinColumn(name = "operateur_id", nullable = false)
    private Utilisateur operateur;

    @ManyToOne
    @JoinColumn(name = "lot_id", nullable = false)
    private Lot lot;

    @ManyToOne
    @JoinColumn(name = "silo_id", nullable = false)
    private Silo silo;

    @ManyToOne
    @JoinColumn(name = "typeProduit_id"/*, nullable = false*/)
    private TypeProduit typeProduit;

    @ManyToOne
    @JoinColumn(name = "station_id"/*, nullable = false*/)
    private Station station;

    @ManyToOne
    @JoinColumn(name = "silotypeproduit_id"/*, nullable = false*/)
    private SiloTypeProduit siloTypeProduit;

    @ManyToOne
    @JoinColumn(name = "poidsproduit_id"/*, nullable = false*/)
    private PoidsProduit poidsProduit;

    @ManyToOne
    @JoinColumn(name = "stationlot_id"/*, nullable = false*/)
    private StationLot stationLot;

    @Enumerated(EnumType.STRING)
    @Column(name = "qualite", length = 20, nullable = false)
    private Qualite qualite;

    @Column(name = "FULMINE", columnDefinition = "boolean default false", nullable = false)
    private Boolean fulmine;

    @Column(name = "CONFORME", columnDefinition = "boolean default false", nullable = false)
    private Boolean conforme;

    @Column(name = "expedier", columnDefinition = "boolean default false", nullable = false)
    private Boolean expedier;

    @Column(name = "arecycler", columnDefinition = "boolean default false", nullable = false)
    private Boolean arecycler;

    @Column(name = "encours", columnDefinition = "boolean default true", nullable = false)
    private Boolean encours;

    @OneToMany(mappedBy = "produit", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    @ToString.Exclude
    private List<CommentaireProduit>  commentaires= new ArrayList<>();

}
