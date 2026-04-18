package org.example.petsservice;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableRabbit
public class PetsServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(PetsServiceApplication.class, args);
    }
}
