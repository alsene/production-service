package com.production.api.model.mapper;

import com.production.api.model.Diplome;
import com.production.api.model.dto.DiplomeDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface DiplomeMapper {

    @Mapping(ignore = true, target = "id")
    Diplome toEntity(DiplomeDTO objDTO);

    Diplome toEntityForUpdate(DiplomeDTO objDTO);

    @Mapping(ignore = true, target = "id")
    DiplomeDTO toDto(Diplome obj);

    DiplomeDTO toDtoForUpdate(Diplome obj);

    void updateObjFromDto(DiplomeDTO source, @MappingTarget Diplome destination);
}

