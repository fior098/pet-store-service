package org.example.petsservice.model;

import org.example.petsservice.model.enums.CatColor;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Pet {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String type;

    @Enumerated(EnumType.STRING)
    private CatColor color;

    private Long ownerId;
}
