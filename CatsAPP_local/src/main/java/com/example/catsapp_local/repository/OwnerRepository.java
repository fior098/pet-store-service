package com.example.catsapp_local.repository;

import com.example.catsapp_local.entity.Owner;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OwnerRepository extends JpaRepository<Owner, Long> {
    // Поиск владельца по имени
    Owner findByName(String name);

    // Поиск владельца по телефону
    Owner findByPhone(String phone);
}
