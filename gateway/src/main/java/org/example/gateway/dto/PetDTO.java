package org.example.gateway.dto;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

public class PetDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String name;
    private String color;
    private LocalDate birthDate;
    private Long ownerId; // внешний идентификатор владельца
    private List<Long> friendsIds;

    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public Long getOwnerId() { return ownerId; }
    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }
    public List<Long> getFriendsIds() { return friendsIds; }
    public void setFriendsIds(List<Long> friendsIds) { this.friendsIds = friendsIds; }

    public void setType(String кошка) {
    }
}
