package com.production.api.model.mapper;

import com.production.api.model.DemandeConge;
import com.production.api.model.dto.DemandeCongeDTO;
import com.production.api.util.StatutConge;
import com.production.api.util.TypeConge;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.Arrays;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface DemandeCongeMapper {

    @Mapping(ignore = true, target = "id")
    @Mapping(target = "status", source = "status", qualifiedByName = "stringToStatutCongeDefaut")
    @Mapping(target = "typeConge", source = "typeConge", qualifiedByName = "stringToTypeCongeDefaut")
    DemandeConge toEntity(DemandeCongeDTO objDTO);

    @Mapping(target = "status", source = "status", qualifiedByName = "stringToStatutCongeDefaut")
    @Mapping(target = "typeConge", source = "typeConge", qualifiedByName = "stringToTypeCongeDefaut")
    DemandeConge toEntityForUpdate(DemandeCongeDTO objDTO);

    @Mapping(target = "status", source = "status", qualifiedByName = "statutCongeToString")
    @Mapping(target = "typeConge", source = "typeConge", qualifiedByName = "typeCongeToString")
    DemandeCongeDTO toDto(DemandeConge obj);

    @Mapping(target = "status", source = "status", qualifiedByName = "statutCongeToString")
    @Mapping(target = "typeConge", source = "typeConge", qualifiedByName = "typeCongeToString")
    DemandeCongeDTO toDtoForUpdate(DemandeConge obj);

    @Mapping(target = "status", source = "status", qualifiedByName = "stringToStatutConge")
    @Mapping(target = "typeConge", source = "typeConge", qualifiedByName = "stringToTypeConge")
    void updateObjFromDto(DemandeCongeDTO source, @MappingTarget DemandeConge destination);

    /** String (insensible à la casse) -> enum ; null si vide (pas de mise à jour). */
    @Named("stringToStatutConge")
    default StatutConge stringToStatutConge(String status) {
        if (status == null || status.isBlank()) {
            return null;
        }
        try {
            return Arrays.stream(StatutConge.values())
                    .filter(s -> s.getValue().equals(status))
                    .findFirst()
                    .orElse(null);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Status de congé invalide: " + status
                    + " (valeurs: EN_ATTENTE, APPROUVE, REFUSE)");
        }
    }

    /** Idem, mais EN_ATTENTE si vide (création). */
    @Named("stringToStatutCongeDefaut")
    default StatutConge stringToStatutCongeDefaut(String status) {
        StatutConge result = stringToStatutConge(status);
        return result == null ? StatutConge.EN_ATTENTE : result;
    }

    @Named("statutCongeToString")
    default String statutCongeToString(StatutConge status) {
        return status == null ? null : status.name();
    }


    /** String (insensible à la casse) -> enum ; null si vide (pas de mise à jour). */
    @Named("stringToTypeConge")
    default TypeConge stringToTypeConge(String typeConge) {
        if (typeConge == null || typeConge.isBlank()) {
            return null;
        }
        try {
            return Arrays.stream(TypeConge.values())
                    .filter(t -> t.getValue().equals(typeConge))
                    .findFirst()
                    .orElse(null);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Type de congé invalide: " + typeConge
                    + " (valeurs: CONGE_PAYE, CONGE_SANS_SOLDE, CONGE_ABSENCE)");
        }
    }

    /** Idem, mais CONGE_PAYE si vide (création). */
    @Named("stringToTypeCongeDefaut")
    default TypeConge stringToTypeCongeDefaut(String typeConge) {
        TypeConge result = stringToTypeConge(typeConge);
        return result == null ? TypeConge.CONGE_PAYE : result;
    }

    @Named("typeCongeToString")
    default String typeCongeToString(TypeConge typeConge) {
        return typeConge == null ? null : typeConge.name();
    }
}

