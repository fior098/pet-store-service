package org.example.gateway.service;

import org.example.gateway.dto.PetDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetGatewayService {
    private final RabbitTemplate rabbitTemplate;

    public PetGatewayService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    private static final String EXCHANGE = "petsExchange";

    public void sendPetRequest(PetDTO petDTO) {
        rabbitTemplate.convertAndSend(EXCHANGE, "petsQueue", petDTO);
    }

    public List<PetDTO> getAllPets() {
        Object response = rabbitTemplate.convertSendAndReceive(EXCHANGE, "pets.getAll", "");
        if (response instanceof List<?>) {
            return (List<PetDTO>) response;
        }
        throw new RuntimeException("Failed to fetch pets from backend");
    }

    public void updatePet(Long id, PetDTO petDTO) {
        petDTO.setId(id);
        rabbitTemplate.convertAndSend(EXCHANGE, "pets.update", petDTO);
    }

    public void deletePet(Long id) {
        rabbitTemplate.convertAndSend(EXCHANGE, "pets.delete", id);
    }
}