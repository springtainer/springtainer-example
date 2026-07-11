package com.avides.springboot.springtainer.example.product.event;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import com.avides.springboot.springtainer.example.product.Product;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ProductEventPublisher
{
    public static final String EXCHANGE = "product-events";

    public static final String ROUTING_KEY = "product.created";

    private final RabbitTemplate rabbitTemplate;

    public void publishCreated(Product product)
    {
        rabbitTemplate.convertAndSend(EXCHANGE, ROUTING_KEY, new ProductCreatedEvent(product.getId().longValue(), product.getName()));
    }
}
