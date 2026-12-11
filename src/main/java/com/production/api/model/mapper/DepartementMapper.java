package com.production.api.model.mapper;

import com.production.api.model.Departement;
import com.production.api.model.dto.DepartementDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface DepartementMapper {

    @Mapping(ignore = true, target = "id")
    Departement toEntity(DepartementDTO objDTO);

    Departement toEntityForUpdate(DepartementDTO objDTO);

    @Mapping(ignore = true, target = "id")
    DepartementDTO toDto(Departement obj);

    DepartementDTO toDtoForUpdate(Departement obj);

    void updateObjFromDto(DepartementDTO source, @MappingTarget Departement destination);
}

