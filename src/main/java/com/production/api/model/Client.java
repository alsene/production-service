package com.production.api.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "client")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Client extends AbstractEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "nom", length = 255, nullable = false)
    private String nom;

    @Column(name = "email", length = 255, nullable = false)
    private String email;

    @Column(name = "telephone", length = 255, nullable = false)
    private String telephone;

    @Column(name = "numero", length = 20, nullable = false)
    private String numero;

    @Column(name = "rue", length = 255, nullable = false)
    private String rue;

    @Column(name = "ville", length = 255, nullable = false)
    private String ville;

    @Column(name = "pays", length = 255, nullable = false)
    private String pays;

    @Column(name = "code_postal", length = 10, nullable = false)
    private String codePostal;
}
