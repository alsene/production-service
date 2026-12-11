package com.production.api.model.mapper;

import com.production.api.model.Conge;
import com.production.api.model.dto.CongeDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface CongeMapper {

    @Mapping(ignore = true, target = "id")
    Conge toEntity(CongeDTO objDTO);

    Conge toEntityForUpdate(CongeDTO objDTO);

    @Mapping(ignore = true, target = "id")
    CongeDTO toDto(Conge obj);

    CongeDTO toDtoForUpdate(Conge obj);

    void updateObjFromDto(CongeDTO source, @MappingTarget Conge destination);
}

