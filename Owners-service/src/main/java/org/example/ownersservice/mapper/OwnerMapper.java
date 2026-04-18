package org.example.ownersservice.mapper;

import lombok.experimental.UtilityClass;
import org.example.ownersservice.dto.OwnerDTO;
import org.example.ownersservice.model.Owner;

@UtilityClass
public class OwnerMapper {

    public OwnerDTO toDTO(Owner owner) {
        if (owner == null) return null;
        OwnerDTO dto = new OwnerDTO();
        dto.setId(owner.getId());
        dto.setName(owner.getName());
        dto.setPetIds(owner.getPetIds());
        return dto;
    }

    public Owner toEntity(OwnerDTO dto) {
        if (dto == null) return null;
        Owner owner = new Owner();
        owner.setId(dto.getId());
        owner.setName(dto.getName());
        owner.setPetIds(dto.getPetIds());
        return owner;
    }
}

