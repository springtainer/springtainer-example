package com.avides.springboot.springtainer.example.product;

import java.time.Duration;
import java.util.Optional;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductCacheService
{
    private static final String KEY_PREFIX = "product:";

    private static final Duration TTL = Duration.ofMinutes(10);

    private final RedisTemplate<String, Product> productRedisTemplate;

    public void put(Product product)
    {
        productRedisTemplate.opsForValue().set(KEY_PREFIX + product.getId(), product, TTL);
    }

    public Optional<Product> get(long id)
    {
        return Optional.ofNullable(productRedisTemplate.opsForValue().get(KEY_PREFIX + id));
    }
}
