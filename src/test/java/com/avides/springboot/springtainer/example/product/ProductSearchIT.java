package com.avides.springboot.springtainer.example.product;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

import com.avides.springboot.springtainer.example.AbstractIT;

class ProductSearchIT extends AbstractIT
{
    @Test
    void search_noMatches_returnsEmptyList()
    {
        var results = restTemplate.getForObject("/products/search?q=Nonexistent", ProductDocument[].class);

        assertThat(results).isEmpty();
    }
}
