package org.example.gateway.dto;

import java.io.Serializable;
import java.util.List;

public class OwnerDTO implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long id;
    private String name;
    private List<Long> petIds;

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Long> getPetIds() { return petIds; }
    public void setPetIds(List<Long> petIds) { this.petIds = petIds; }
}
