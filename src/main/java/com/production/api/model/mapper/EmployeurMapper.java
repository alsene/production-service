package com.production.api.model.mapper;

import com.production.api.model.Employeur;
import com.production.api.model.dto.EmployeurDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface EmployeurMapper {

    @Mapping(ignore = true, target = "id")
    Employeur toEntity(EmployeurDTO objDTO);

    Employeur toEntityForUpdate(EmployeurDTO objDTO);

    @Mapping(ignore = true, target = "id")
    EmployeurDTO toDto(Employeur obj);

    EmployeurDTO toDtoForUpdate(Employeur obj);

    void updateObjFromDto(EmployeurDTO source, @MappingTarget Employeur destination);
}

