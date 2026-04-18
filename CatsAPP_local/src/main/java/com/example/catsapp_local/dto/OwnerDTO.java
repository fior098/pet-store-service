package com.example.catsapp_local.dto;

import java.util.List;

public class OwnerDTO {
    private Long id;
    private String name;
    private String phone;
    private int age;
    private List<Long> petIds;

    public OwnerDTO() {}

    public OwnerDTO(Long id, String name, String phone, int age, List<Long> petIds) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.age = age;
        this.petIds = petIds;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public List<Long> getPetIds() { return petIds; }
    public void setPetIds(List<Long> petIds) { this.petIds = petIds; }

    @Override
    public String toString() {
        return "OwnerDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", age=" + age +
                ", petIds=" + petIds +
                '}';
    }
}