package com.example.catsapp_local.dto;

public class CatDTO {
    private Long id;
    private String name;
    private String color;
    private int age;
    private double tailLength;
    private Long ownerId;

    public CatDTO() {}

    public CatDTO(Long id, String name, String color, int age, double tailLength, Long ownerId) {
        this.id = id;
        this.name = name;
        this.color = color;
        this.age = age;
        this.tailLength = tailLength;
        this.ownerId = ownerId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public double getTailLength() { return tailLength; }
    public void setTailLength(double tailLength) { this.tailLength = tailLength; }
    public Long getOwnerId() { return ownerId; }
    public void setOwnerId(Long ownerId) { this.ownerId = ownerId; }

    @Override
    public String toString() {
        return "CatDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", color='" + color + '\'' +
                ", age=" + age +
                ", tailLength=" + tailLength +
                ", ownerId=" + ownerId +
                '}';
    }
}