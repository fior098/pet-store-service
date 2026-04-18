package org.example.petsservice.dto;

import org.example.petsservice.model.enums.CatColor;
import lombok.Data;

@Data
public class PetDTO {
    private Long id;
    private String name;
    private String type;
    private CatColor color;
    private Long ownerId;
}
