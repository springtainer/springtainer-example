package com.avides.springboot.springtainer.example.product;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.http.HttpStatus.NOT_FOUND;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;

import com.avides.springboot.springtainer.example.AbstractIT;

class ProductGetIT extends AbstractIT
{
    private static final String CACHE_KEY_PREFIX = "product:";

    @Autowired
    private RedisTemplate<String, Product> productRedisTemplate;

    @Test
    void getUnknownProduct_returns404()
    {
        var response = restTemplate.getForEntity("/products/999999", Product.class);

        assertThat(response.getStatusCode()).isEqualTo(NOT_FOUND);
    }

    @Test
    void getProduct_cacheMissFallsBackToDatabaseAndRefillsCache()
    {
        var request = new Product(null, "Demo Chair", "A comfortable chair", new BigDecimal("49.99"));
        var created = restTemplate.postForObject("/products", request, Product.class);

        productRedisTemplate.delete(CACHE_KEY_PREFIX + created.getId());

        var fetched = restTemplate.getForObject("/products/" + created.getId(), Product.class);
        assertThat(fetched.getName()).isEqualTo("Demo Chair");

        assertThat(productRedisTemplate.opsForValue().get(CACHE_KEY_PREFIX + created.getId())).isNotNull();
    }
}
