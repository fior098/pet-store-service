package com.example.catsapp_local.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Owner {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String phone;

    private int age;

    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Cat> pets;

    public Owner() {}

    public Owner(Long id, String name, String phone, int age, List<Cat> pets) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.age = age;
        this.pets = pets;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public List<Cat> getPets() { return pets; }
    public void setPets(List<Cat> pets) { this.pets = pets; }
}
