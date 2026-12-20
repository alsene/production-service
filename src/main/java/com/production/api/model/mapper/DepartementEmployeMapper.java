package com.production.api.model.mapper;
import com.production.api.model.DepartementEmploye;
import com.production.api.model.dto.DepartementEmployeDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface DepartementEmployeMapper {
    @Mapping(ignore = true, target = "id")
    DepartementEmploye toEntity(DepartementEmployeDTO objDTO);

    DepartementEmploye toEntityForUpdate(DepartementEmployeDTO objDTO);

    DepartementEmployeDTO toDto(DepartementEmploye obj);

    DepartementEmployeDTO toDtoForUpdate(DepartementEmploye obj);

    void updateObjFromDto(DepartementEmployeDTO source, @MappingTarget DepartementEmploye destination);
}
