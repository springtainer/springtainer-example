package com.avides.springboot.springtainer.example.product;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.avides.springboot.springtainer.example.product.event.ProductEventPublisher;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService
{
    private final ProductRepository productRepository;

    private final ProductSearchService productSearchService;

    private final ProductCacheService productCacheService;

    private final ProductEventPublisher productEventPublisher;

    public Product create(Product product)
    {
        var saved = productRepository.save(product);
        productSearchService.index(saved);
        productCacheService.put(saved);
        productEventPublisher.publishCreated(saved);
        return saved;
    }

    public Optional<Product> findById(long id)
    {
        return productCacheService.get(id).or(() -> refreshFromDatabase(id));
    }

    public List<ProductDocument> search(String query)
    {
        return productSearchService.search(query);
    }

    private Optional<Product> refreshFromDatabase(long id)
    {
        var fromDatabase = productRepository.findById(id);
        fromDatabase.ifPresent(productCacheService::put);
        return fromDatabase;
    }
}
