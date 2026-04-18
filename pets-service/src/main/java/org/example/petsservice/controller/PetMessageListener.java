package org.example.petsservice.controller;

import org.example.petsservice.dto.PetDTO;
import org.example.petsservice.service.PetService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PetMessageListener {

    private final PetService petService;
    @RabbitListener(queues = "petsQueue")
    public List<PetDTO> handleGetAllPets(String message) {
        return petService.getAllPets();
    }

    // Конструктор для внедрения зависимости
    public PetMessageListener(PetService petService) {
        this.petService = petService;
    }

    @RabbitListener(queues = "petsQueue")
    public void handlePetCreate(PetDTO dto) {
        petService.createPet(dto);
    }
}
