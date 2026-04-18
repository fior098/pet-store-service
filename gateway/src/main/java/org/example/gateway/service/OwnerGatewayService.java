package org.example.gateway.service;

import org.example.gateway.dto.OwnerDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OwnerGatewayService {
    private final RabbitTemplate rabbitTemplate;

    public OwnerGatewayService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    private static final String EXCHANGE = "ownersExchange";

    public void sendOwnerRequest(OwnerDTO ownerDTO) {
        rabbitTemplate.convertAndSend(EXCHANGE, "ownersQueue", ownerDTO);
    }

    public List<OwnerDTO> getAllOwners() {
        Object response = rabbitTemplate.convertSendAndReceive(EXCHANGE, "owners.getAll", "");
        if (response instanceof List<?>) {
            // Приведение с unchecked warning, можно безопасно обработать:
            return (List<OwnerDTO>) response;
        }
        throw new RuntimeException("Failed to fetch owners from backend");
    }

    public void updateOwner(Long id, OwnerDTO ownerDTO) {
        ownerDTO.setId(id);
        rabbitTemplate.convertAndSend(EXCHANGE, "owners.update", ownerDTO);
    }

    public void deleteOwner(Long id) {
        rabbitTemplate.convertAndSend(EXCHANGE, "owners.delete", id);
    }
}
