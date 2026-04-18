package com.example.catsapp_local.mapper;

import com.example.catsapp_local.dto.CatDTO;
import com.example.catsapp_local.entity.Cat;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CatMapper {
    @Mapping(source = "owner.id", target = "ownerId")
    CatDTO toDTO(Cat cat);

    @Mapping(source = "ownerId", target = "owner.id")
    Cat toEntity(CatDTO catDTO);
}