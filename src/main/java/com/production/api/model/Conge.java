package com.production.api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.production.api.util.Qualite;
import com.production.api.util.TypeConge;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Entity
@Table(name = "conge")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class Conge extends AbstractEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_conge", length = 20, nullable = false)
    private TypeConge typeConge;

    @Column(name = "DATE_DEBUT", updatable = false, length = 19)
    @DateTimeFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    @JsonIgnore
    private Date DateDebut = new Date();

    @Column(name = "DATE_FIN", updatable = false, length = 19)
    @DateTimeFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    @JsonIgnore
    private Date DateFin = new Date();
}
