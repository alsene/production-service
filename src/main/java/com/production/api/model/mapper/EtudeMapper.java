package com.production.api.model.mapper;

import com.production.api.model.Etude;
import com.production.api.model.dto.EtudeDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface EtudeMapper {

    @Mapping(ignore = true, target = "id")
    Etude toEntity(EtudeDTO objDTO);

    Etude toEntityForUpdate(EtudeDTO objDTO);

    @Mapping(ignore = true, target = "id")
    EtudeDTO toDto(Etude obj);

    EtudeDTO toDtoForUpdate(Etude obj);

    void updateObjFromDto(EtudeDTO source, @MappingTarget Etude destination);
}

