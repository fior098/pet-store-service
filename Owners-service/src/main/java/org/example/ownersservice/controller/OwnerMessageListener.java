package org.example.ownersservice.controller;

import org.example.ownersservice.dto.OwnerDTO;
import org.example.ownersservice.service.OwnerService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OwnerMessageListener {

    private final OwnerService ownerService;

    public OwnerMessageListener(OwnerService ownerService) {
        this.ownerService = ownerService;
    }

    @RabbitListener(queues = "ownersQueue")
    public void handleOwnerCreate(OwnerDTO dto) {
        ownerService.createOwner(dto);
    }
}
