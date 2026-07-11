package com.avides.springboot.springtainer.example.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.avides.springboot.springtainer.example.product.event.ProductEventPublisher;

@Configuration
public class RabbitConfig
{
    public static final String PRODUCT_CREATED_QUEUE = "product-created-queue";

    @Bean
    public TopicExchange productEventsExchange()
    {
        return new TopicExchange(ProductEventPublisher.EXCHANGE);
    }

    @Bean
    public Queue productCreatedQueue()
    {
        return new Queue(PRODUCT_CREATED_QUEUE);
    }

    @Bean
    public Binding productCreatedBinding(Queue productCreatedQueue, TopicExchange productEventsExchange)
    {
        return BindingBuilder.bind(productCreatedQueue).to(productEventsExchange).with(ProductEventPublisher.ROUTING_KEY);
    }

    @Bean
    public MessageConverter messageConverter()
    {
        return new Jackson2JsonMessageConverter();
    }
}
