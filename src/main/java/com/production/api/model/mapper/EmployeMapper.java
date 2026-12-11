package com.production.api.model.mapper;

import com.production.api.model.Employe;
import com.production.api.model.dto.EmployeDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface EmployeMapper {

    @Mapping(ignore = true, target = "id")
    Employe toEntity(EmployeDTO objDTO);


    Employe toEntityForUpdate(EmployeDTO objDTO);

    EmployeDTO toDto(Employe obj);

    EmployeDTO toEmployeDTO(Employe obj);

    default List<EmployeDTO> toEmployeDTOList(List<Employe> source) {
        if (source == null) {
            return null;
        }
        return source.stream().map(this::toEmployeDTO).toList();
    }

    EmployeDTO toDtoForUpdate(Employe obj);

    void updateObjFromDto(EmployeDTO source, @MappingTarget Employe destination);

}
