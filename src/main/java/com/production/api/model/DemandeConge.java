package com.production.api.model;

import com.production.api.util.StatutConge;
import com.production.api.util.TypeConge;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "demande_conge")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class DemandeConge extends AbstractEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employe_id", nullable = false)
    private Employe employe;

    @Column(name = "motif")
    private String motif;

    @Column(name = "date_demande")
    private LocalDate dateDemande;

    @Column(name = "nombre_jours")
    private String nombreJours;

    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "date_fin", nullable = false)
    private LocalDate dateFin;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20, nullable = false)
    private StatutConge status = StatutConge.EN_ATTENTE;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_conge", length = 20, nullable = false)
    private TypeConge typeConge = TypeConge.CONGE_PAYE;
}
