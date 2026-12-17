package com.production.api.model.mapper;

import com.production.api.model.DemandeConge;
import com.production.api.model.dto.DemandeCongeDTO;
import com.production.api.util.StatutConge;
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
    DemandeConge toEntity(DemandeCongeDTO objDTO);

    @Mapping(target = "status", source = "status", qualifiedByName = "stringToStatutCongeDefaut")
    DemandeConge toEntityForUpdate(DemandeCongeDTO objDTO);

    @Mapping(target = "status", source = "status", qualifiedByName = "statutCongeToString")
    DemandeCongeDTO toDto(DemandeConge obj);

    @Mapping(target = "status", source = "status", qualifiedByName = "statutCongeToString")
    DemandeCongeDTO toDtoForUpdate(DemandeConge obj);

    @Mapping(target = "status", source = "status", qualifiedByName = "stringToStatutConge")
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
}

