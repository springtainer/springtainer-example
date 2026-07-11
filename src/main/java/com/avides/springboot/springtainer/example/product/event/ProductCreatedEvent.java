package com.avides.springboot.springtainer.example.product.event;

public record ProductCreatedEvent(long productId, String name)
{
}
