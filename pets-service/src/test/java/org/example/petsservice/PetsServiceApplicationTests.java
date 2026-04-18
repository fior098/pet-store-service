package org.example.petsservice;

import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.stereotype.Component;
import org.example.gateway.dto.PetDTO;
import org.example.petsservice.model.enums.CatColor;


@Component
@SpringBootTest
class PetsServiceApplicationTests {

    PetsServiceApplicationTests(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Test
    void contextLoads() {
    }
    private RabbitTemplate rabbitTemplate;

    public void PetMessageSender(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void sendPetCreate() {
        PetDTO pet = new PetDTO();
        pet.setName("Барсик");
        pet.setType("Кошка");
        pet.setColor(String.valueOf(CatColor.GINGER));
        pet.setOwnerId(1L);

        rabbitTemplate.convertAndSend("petsQueue", pet);
        System.out.println("Сообщение отправлено");
    }
}

