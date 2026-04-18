package org.example.ownersservice.dto;

import lombok.Data;
import java.util.List;

@Data
public class OwnerDTO {
    private Long id;
    private String name;
    private List<Long> petIds;
}
