package com.production.api.model.mapper;

import com.production.api.model.Role;
import com.production.api.model.dto.RoleDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface RoleMapper {

    @Mapping(ignore = true, target = "id")
    Role toEntity(RoleDTO objDTO);

    Role toEntityForUpdate(RoleDTO objDTO);

    @Mapping(ignore = true, target = "id")
    RoleDTO toDto(Role obj);

    RoleDTO toDtoForUpdate(Role obj);

    void updateObjFromDto(RoleDTO source, @MappingTarget Role destination);
}

