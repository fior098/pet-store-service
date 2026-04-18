package com.example.catsapp_local.mapper;

import com.example.catsapp_local.dto.OwnerDTO;
import com.example.catsapp_local.entity.Owner;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface OwnerMapper {
    OwnerDTO toDTO(Owner owner);
    Owner toEntity(OwnerDTO ownerDTO);
}
