package org.example.gateway.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.support.converter.DefaultJackson2JavaTypeMapper;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String PETS_QUEUE = "petsQueue";
    public static final String OWNERS_QUEUE = "ownersQueue";

    public static final String PETS_EXCHANGE = "petsExchange";
    public static final String OWNERS_EXCHANGE = "ownersExchange";

    @Bean
    public Queue petsQueue() {
        return new Queue(PETS_QUEUE);
    }

    @Bean
    public Queue ownersQueue() {
        return new Queue(OWNERS_QUEUE);
    }

    @Bean
    public DirectExchange petsExchange() {
        return new DirectExchange(PETS_EXCHANGE);
    }

    @Bean
    public DirectExchange ownersExchange() {
        return new DirectExchange(OWNERS_EXCHANGE);
    }

    @Bean
    public Binding petsBindingCreate() {
        return BindingBuilder.bind(petsQueue()).to(petsExchange()).with("petsQueue");
    }

    @Bean
    public Binding petsBindingGetAll() {
        return BindingBuilder.bind(petsQueue()).to(petsExchange()).with("pets.getAll");
    }

    @Bean
    public Binding petsBindingUpdate() {
        return BindingBuilder.bind(petsQueue()).to(petsExchange()).with("pets.update");
    }

    @Bean
    public Binding petsBindingDelete() {
        return BindingBuilder.bind(petsQueue()).to(petsExchange()).with("pets.delete");
    }

    @Bean
    public Binding ownersBindingCreate() {
        return BindingBuilder.bind(ownersQueue()).to(ownersExchange()).with("ownersQueue");
    }

    @Bean
    public Binding ownersBindingGetAll() {
        return BindingBuilder.bind(ownersQueue()).to(ownersExchange()).with("owners.getAll");
    }

    @Bean
    public Binding ownersBindingUpdate() {
        return BindingBuilder.bind(ownersQueue()).to(ownersExchange()).with("owners.update");
    }

    @Bean
    public Binding ownersBindingDelete() {
        return BindingBuilder.bind(ownersQueue()).to(ownersExchange()).with("owners.delete");
    }

    @Bean
    public MessageConverter messageConverter() {
        Jackson2JsonMessageConverter converter = new Jackson2JsonMessageConverter();
        DefaultJackson2JavaTypeMapper typeMapper = new DefaultJackson2JavaTypeMapper();
        typeMapper.setTrustedPackages("*");
        converter.setJavaTypeMapper(typeMapper);
        return converter;
    }

    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(ConnectionFactory connectionFactory) {
        SimpleRabbitListenerContainerFactory factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(messageConverter());
        return factory;
    }
}
