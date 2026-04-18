package com.example.catsapp_local.entity;

import jakarta.persistence.*;

@Entity
public class Cat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String color;
    private int age;
    private double tailLength;

    @ManyToOne
    @JoinColumn(name = "owner_id", nullable = false)
    private Owner owner;

    public Cat() {}

    public Cat(Long id, String name, String color, int age, double tailLength, Owner owner) {
        this.id = id;
        this.name = name;
        this.color = color;
        this.age = age;
        this.tailLength = tailLength;
        this.owner = owner;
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
    public Owner getOwner() { return owner; }
    public void setOwner(Owner owner) { this.owner = owner; }
}