package org.example.petsservice.mapper;

import lombok.experimental.UtilityClass;
import org.example.petsservice.dto.PetDTO;
import org.example.petsservice.model.Pet;

@UtilityClass
public class PetMapper {

    public PetDTO toDTO(Pet pet) {
        if (pet == null) return null;
        PetDTO dto = new PetDTO();
        dto.setId(pet.getId());
        dto.setName(pet.getName());
        dto.setType(pet.getType());
        dto.setColor(pet.getColor());
        dto.setOwnerId(pet.getOwnerId());
        return dto;
    }

    public Pet toEntity(PetDTO dto) {
        if (dto == null) return null;
        Pet pet = new Pet();
        pet.setId(dto.getId());
        pet.setName(dto.getName());
        pet.setType(dto.getType());
        pet.setColor(dto.getColor());
        pet.setOwnerId(dto.getOwnerId());
        return pet;
    }
}
