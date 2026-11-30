package com.avides.springboot.springtainer.example.product;

import java.io.IOException;
import java.util.List;

import org.springframework.stereotype.Service;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch.core.search.Hit;

import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;

@Service
@RequiredArgsConstructor
public class ProductSearchService
{
    private final ElasticsearchClient elasticsearchClient;

    @SneakyThrows(IOException.class)
    public void index(Product product)
    {
        var id = String.valueOf(product.getId());
        var document = new ProductDocument(id, product.getName(), product.getDescription());

        elasticsearchClient.index(request -> request.index(ProductDocument.INDEX).id(id).document(document));
        elasticsearchClient.indices().refresh(request -> request.index(ProductDocument.INDEX));
    }

    @SneakyThrows(IOException.class)
    public List<ProductDocument> search(String query)
    {
        var response = elasticsearchClient.search(
                request -> request.index(ProductDocument.INDEX)
                        .query(builder -> builder.wildcard(wildcard -> wildcard.field("name").value("*" + query + "*").caseInsensitive(Boolean.TRUE))),
                ProductDocument.class);

        return response.hits().hits().stream().map(Hit::source).toList();
    }
}
