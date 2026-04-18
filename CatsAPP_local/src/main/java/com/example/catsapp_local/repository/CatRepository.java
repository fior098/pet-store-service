package com.example.catsapp_local.repository;

import com.example.catsapp_local.entity.Cat;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CatRepository extends JpaRepository<Cat, Long> {

    @Query("SELECT c FROM Cat c WHERE (:color IS NULL OR c.color = :color) AND (:name IS NULL OR LOWER(c.name) LIKE LOWER(CONCAT('%', :name, '%')))")
    List<Cat> findCatsWithFilters(@Param("color") String color, @Param("name") String name, Pageable pageable);

    Page<Cat> findByColor(String color, Pageable pageable);
    Page<Cat> findByAge(int age, Pageable pageable);
    Page<Cat> findByColorAndAge(String color, int age, Pageable pageable);

    @Query("SELECT c FROM Cat c WHERE c.color = :color AND c.tailLength > :tailLength")
    Page<Cat> findByColorAndTailLengthGreaterThan(String color, double tailLength, Pageable pageable);

    List<Cat> findByOwnerId(Long ownerId);

    @Query("SELECT c FROM Cat c WHERE c.owner.id <> :petId AND c.color = (SELECT c2.color FROM Cat c2 WHERE c2.id = :petId)")
    List<Cat> findFriendsByPetId(Long petId);
}
